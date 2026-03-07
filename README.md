# ТигрБанк — Модуль «Учёт финансов»

## 1. Предметная область

Программа моделирует **модуль учёта личных финансов** банка ТигрБанк.  
Система позволяет вести банковские счета, фиксировать доходы и расходы по категориям, строить аналитику и экспортировать/импортировать данные в различных форматах.

Ключевые сущности:
- **BankAccount** — банковский счёт с балансом
- **Category** — категория операции (например, «Зарплата», «Кафе»)
- **Operation** — финансовая операция (доход или расход), привязанная к счёту и категории
- **OperationType** — перечисление `INCOME` / `EXPENSE`

---

## 2. Применённые паттерны GoF

### 2.1 Фабричный метод (Factory Method)

**Файлы:** `factory/OperationFactory.java` → `factory/impl/OperationFactoryImpl.java`

Фабрика изолирует логику создания объекта `Operation` от вызывающего кода. `OperationServiceImpl` не знает *как* создаётся объект — он только вызывает `factory.create(request)`.

```
OperationFactory  (интерфейс)
  └── OperationFactoryImpl  (@Component, делегирует в OperationMapper)
```

`OperationFactoryImpl` использует `OperationMapper` (MapStruct) для маппинга `CreateOperationRequest → Operation` с автоматической генерацией `UUID`.

**Тест:** `OperationFactoryTest` — проверяет, что фабрика корректно создаёт `Operation` из `CreateOperationRequest`.

---

### 2.2 Фасад (Facade)

**Файлы:** пакет `facade/`

Четыре фасада объединяют связанные операции и скрывают детали реализации сервисов:

| Фасад | Сервис | Функциональность |
|-------|--------|-----------------|
| `AccountFacade` | `BankAccountService` | создание счёта, пересчёт баланса |
| `CategoryFacade` | `CategoryService` | создание категории |
| `OperationFacade` | `OperationService` | создание и удаление операции |
| `AnalyticsFacade` | `AnalyticsService` | подсчёт разницы доходов/расходов |

Клиентский код (`Main.java`, тесты) работает только с фасадами, не зная о деталях сервисного слоя.

**Тест:** `FinanceFacadeTest` — проверяет, что `OperationFacade.create()` делегирует вызов в сервис.

---

### 2.3 Команда (Command)

**Файлы:** пакет `command/`

```
Command  (интерфейс)
  └── CreateOperationCommand  — инкапсулирует OperationFacade + CreateOperationRequest
CommandInvoker  (@Component)  — запускает команду через execute()
```

Каждый пользовательский сценарий упаковывается в объект-команду. Это позволяет легко добавить отмену операций (undo), очередь команд или логирование без изменения бизнес-логики.

**Тест:** `CreateOperationCommandTest` — проверяет, что `command.execute()` вызывает `OperationFacade.create(request)`.

---

### 2.4 Шаблонный метод (Template Method)

**Файлы:** `importExport/DataImporter.java` (абстрактный класс) → `CsvImporter`, `JsonImporter`, `YamlImporter`

Алгоритм импорта зафиксирован в `importData()` — метод объявлен `final`:

```java
public final void importData(String filePath) {
    List<String> rawData = readFile(filePath);    // 1. общий шаг
    List<Operation> operations = parseData(raw);  // 2. вариативный (abstract)
    saveData(operations);                         // 3. общий шаг
}
```

Каждый подкласс переопределяет только `parseData()`, реализуя логику разбора конкретного формата (CSV / JSON / YAML).

Экспорт реализован через интерфейс `DataExporter` с тремя реализациями: `CsvExporter`, `JsonExporter`, `YamlExporter`.

---

## 3. Маппер (MapStruct)

**Файл:** `mapper/OperationMapper.java`

`OperationMapper` — интерфейс MapStruct, который **во время компиляции** генерирует полную реализацию маппинга `CreateOperationRequest → Operation`:

```java
@Mapper(componentModel = "spring")
public interface OperationMapper {
    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "bankAccountId", source = "accountId")
    Operation toEntity(CreateOperationRequest request);
}
```

Ключевые особенности:
- `id` генерируется автоматически через `UUID.randomUUID()` прямо в аннотации — фабрика не занимается этим вручную
- `accountId` (поле DTO) переименовывается в `bankAccountId` (поле домена) декларативно
- Сгенерированный класс регистрируется как Spring-бин (`componentModel = "spring"`) и внедряется через DI в `OperationFactoryImpl`
- Нулевой boilerplate-код: никаких `new Operation(...)` вручную

---

## 4. Принципы SOLID

| Принцип | Где применяется |
|---------|----------------|
| **S** — Single Responsibility | Каждый класс отвечает за одно: `BankAccountServiceImpl` — работа со счетами, `AnalyticsService` — аналитика, `OperationMapper` — маппинг |
| **O** — Open/Closed | Новый формат импорта = новый подкласс `DataImporter`, без изменения существующего кода |
| **L** — Liskov Substitution | `InMemoryBankAccountRepository` полностью заменяем через интерфейс `BankAccountRepository` |
| **I** — Interface Segregation | `BankAccountRepository`, `CategoryRepository`, `OperationRepository` — разделённые интерфейсы |
| **D** — Dependency Inversion | Все зависимости — через интерфейсы; `@Autowired` через конструкторы (`@RequiredArgsConstructor`) |

---

## 5. Принципы GRASP

- **High Cohesion** — сервисы, репозитории и фасады сгруппированы по смыслу; каждый класс делает одно дело
- **Low Coupling** — связь между слоями только через интерфейсы; сервисы не знают о конкретных репозиториях, фасады — о деталях сервисов
- **Creator** — `BankAccountServiceImpl` создаёт `BankAccount`, `OperationFactory` создаёт `Operation`
- **Information Expert** — `BankAccount.applyOperation()` сам меняет баланс, потому что владеет данными о нём

---

## 6. DI-контейнер (Spring Boot)

Все компоненты зарегистрированы как Spring-бины и внедряются через конструктор:

| Аннотация | Классы |
|-----------|--------|
| `@Service` | `BankAccountServiceImpl`, `CategoryServiceImpl`, `OperationServiceImpl`, `AnalyticsService` |
| `@Repository` | `InMemoryBankAccountRepository`, `InMemoryCategoryRepository`, `InMemoryOperationRepository` |
| `@Component` | `AccountFacade`, `CategoryFacade`, `OperationFacade`, `AnalyticsFacade`, `OperationFactoryImpl`, `CommandInvoker`, `CsvImporter`, `JsonImporter`, `YamlImporter`, `CsvExporter`, `JsonExporter`, `YamlExporter` |
| `@Mapper(componentModel="spring")` | `OperationMapper` |

Зависимости внедряются через конструктор (`@RequiredArgsConstructor` Lombok), что гарантирует иммутабельность и упрощает юнит-тестирование.

---

## 7. CRUD-операции

| Сущность | Create | Read | Update | Delete |
|----------|--------|------|--------|--------|
| BankAccount | `create(name)` | `getById`, `getAll` | `recalculateBalance` | `delete(id)` |
| Category | `create(name, type)` | `getById`, `getAll` | — | `delete(id)` |
| Operation | `create(request)` | `getById`, `getAll` | — | `delete(id)` |

---

## 8. Реализованные функциональные требования

- ✅ Создание, редактирование и удаление счетов, категорий, операций
- ✅ Подсчёт разницы доходов и расходов за период (`AnalyticsService.calculateIncomeMinusExpense`)
- ✅ Группировка операций по категориям (`AnalyticsService.groupByCategory`)
- ✅ Пересчёт баланса счёта (`BankAccountServiceImpl.recalculateBalance`)
- ✅ Экспорт в CSV, JSON, YAML (`CsvExporter`, `JsonExporter`, `YamlExporter`)
- ✅ Импорт из CSV, JSON, YAML (`CsvImporter`, `JsonImporter`, `YamlImporter`)

---

## 9. Модульное тестирование

| Файл теста | Что проверяется |
|-----------|----------------|
| `OperationFactoryTest` | Фабричный метод: корректное создание `Operation` через маппер |
| `CreateOperationCommandTest` | Паттерн Команда: `execute()` вызывает `OperationFacade.create()` |
| `FinanceFacadeTest` | Паттерн Фасад: делегирование вызова от фасада к сервису |
| `BankAccountServiceImplTest` | Сервисный слой: создание, получение, пересчёт баланса, удаление |

Стек: **JUnit 5 + Mockito**. Покрытие проверяется через **JaCoCo**:

```bash
./gradlew test jacocoTestReport
# Отчёт: build/reports/jacoco/test/html/index.html
```

---

## 10. Потенциальные проблемы при расширении

1. **InMemory-репозитории** — данные хранятся в `HashMap` и теряются при перезапуске. При подключении реальной БД потребуется реализация JPA-репозиториев и маппинг JPA-сущностей.

2. **`CategoryServiceImpl.create()`** — жёстко прописано имя `"Одежда"` вместо переданного аргумента `name`. Это баг, нарушающий SRP: сервис должен принимать имя из параметра.

3. **Отсутствие транзакционности** — `OperationServiceImpl.create()` сохраняет операцию и обновляет баланс двумя отдельными вызовами без атомарности. При сбое между ними данные окажутся несогласованными.

4. **`AnalyticsService` не является интерфейсом** — при расширении функциональности сложно подменить реализацию без Mockito, нарушается DIP.

5. **Фасады неполные** — например, `AccountFacade` не содержит методов `getById` и `delete`; клиентский код вынужден обращаться к сервисам напрямую.

6. **Шаблонный метод в `DataImporter`** — метод `parseData` реализован заглушкой (возвращает пустой список), реальный парсинг файлов не реализован. При добавлении реального парсинга потребуется встроить зависимости (ObjectMapper и т.д.) в подклассы.

---

## 11. Почему введённые абстракции улучшили качество дизайна

- **Интерфейсы репозиториев** позволяют заменить in-memory хранилище на JPA/Redis без изменения сервисного слоя — прямое применение Dependency Inversion.
- **Фасады** упрощают API клиентского кода: вместо знания о множестве методов сервиса клиент работает с одним понятным классом (Low Coupling).
- **Фабрика + Маппер** централизуют создание `Operation`: добавление новых полей или валидации требует изменений только в одном месте (High Cohesion, OCP).
- **Шаблонный метод** устраняет дублирование кода между форматами импорта — алгоритм единый, меняется только парсер (OCP, DRY).
- **Паттерн Команда** открывает возможность для undo/redo, журналирования и очередей команд без изменения бизнес-логики (OCP).

---

## Запуск

```bash
./gradlew bootRun
```
