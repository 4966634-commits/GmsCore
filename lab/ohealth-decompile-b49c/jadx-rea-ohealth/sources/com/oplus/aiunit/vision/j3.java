package com.oplus.aiunit.vision;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.lifesense.plugin.ble.data.tracker.setting.ATFunctionType;

/* loaded from: classes7.dex */
public class j3 extends zpa {
    public ATFunctionType b;
    public boolean c;

    public j3() {
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        byte[] bArr = new byte[10];
        bArr[0] = (byte) getCmd();
        byte[] bArrT = o3q.t((short) b().command);
        System.arraycopy(bArrT, 0, bArr, 1, bArrT.length);
        int length = 1 + bArrT.length;
        byte[] bArr2 = new byte[7];
        if (b() == ATFunctionType.ScreenPowerOn) {
            bArr2[6] = (byte) (bArr2[6] | (c() ? (byte) 2 : (byte) 0));
        }
        if (b() == ATFunctionType.ManualExerciseMode) {
            bArr2[6] = (byte) (bArr2[6] | (c() ? (byte) 4 : (byte) 0));
        }
        if (b() == ATFunctionType.LowBatteryReminder) {
            bArr2[6] = (byte) (bArr2[6] | (c() ? (byte) 8 : (byte) 0));
        }
        if (b() == ATFunctionType.HeartbeatDataCollect) {
            bArr2[6] = (byte) (bArr2[6] | (c() ? 1 : 0));
        }
        if (b() == ATFunctionType.scrollDisplay) {
            bArr2[6] = (byte) ((c() ? (byte) 16 : (byte) 0) | bArr2[6]);
        }
        System.arraycopy(bArr2, 0, bArr, length, 7);
        return bArr;
    }

    public ATFunctionType b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public void d(boolean z) {
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        this.a = FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE;
        return FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE;
    }

    public j3(boolean z, ATFunctionType aTFunctionType) {
        this.b = aTFunctionType;
        this.c = z;
    }
}
