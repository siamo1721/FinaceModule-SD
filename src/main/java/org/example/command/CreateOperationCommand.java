package org.example.command;

import lombok.RequiredArgsConstructor;
import org.example.dto.CreateOperationRequest;
import org.example.facade.OperationFacade;

@RequiredArgsConstructor
public class CreateOperationCommand implements Command {

    private final OperationFacade facade;

    private final CreateOperationRequest request;

    @Override
    public void execute() {

        facade.create(request);

    }

}
