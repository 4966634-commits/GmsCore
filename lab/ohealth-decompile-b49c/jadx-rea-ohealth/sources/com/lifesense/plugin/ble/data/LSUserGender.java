package com.lifesense.plugin.ble.data;

/* loaded from: classes7.dex */
public enum LSUserGender {
    Male(0),
    Female(1);

    private int command;

    LSUserGender(int i) {
        this.command = i;
    }

    public int getCommand() {
        return this.command;
    }
}
