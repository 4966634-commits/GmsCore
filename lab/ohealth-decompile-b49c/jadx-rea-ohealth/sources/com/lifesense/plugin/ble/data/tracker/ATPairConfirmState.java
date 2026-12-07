package com.lifesense.plugin.ble.data.tracker;

/* loaded from: classes7.dex */
public enum ATPairConfirmState {
    Success(1),
    Failure(2),
    Unregistered(3),
    Illegal(4),
    Other(255);

    private int command;

    ATPairConfirmState(int i) {
        this.command = i;
    }

    public int getCommand() {
        return this.command;
    }
}
