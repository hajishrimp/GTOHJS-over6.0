package com.gtolib.api.machine.feature;

import net.minecraft.network.chat.Component;

public interface ISpaceWorkspaceMachine {
    boolean isWorkspaceReady();

    Component getWorkspaceNotReadyReason();
}
