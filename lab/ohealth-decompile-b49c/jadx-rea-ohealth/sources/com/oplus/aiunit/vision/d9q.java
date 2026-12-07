package com.oplus.aiunit.vision;

import java.util.UUID;

/* loaded from: classes7.dex */
public class d9q implements haq {
    public final /* synthetic */ a9q a;

    public d9q(a9q a9qVar) {
        this.a = a9qVar;
    }

    @Override // com.oplus.aiunit.vision.haq
    public void a(daq daqVar, boolean z) throws Throwable {
        if (!z) {
            this.a.d.C(daqVar);
            this.a.J();
            return;
        }
        if (daqVar != null) {
            UUID uuidM = daqVar.m();
            UUID uuidN = daqVar.n();
            com.lifesense.plugin.ble.a.a.o oVar = com.lifesense.plugin.ble.a.a.o.DisableDone;
            if (oVar == daqVar.h()) {
                this.a.d.C(daqVar);
                this.a.Z(oVar, uuidN, uuidM);
                return;
            }
            com.lifesense.plugin.ble.a.a.o oVar2 = com.lifesense.plugin.ble.a.a.o.EnableDone;
            if (oVar2 == daqVar.h()) {
                this.a.d.C(daqVar);
                this.a.Z(oVar2, uuidN, uuidM);
                return;
            }
            com.lifesense.plugin.ble.a.a.o oVar3 = com.lifesense.plugin.ble.a.a.o.ReadDone;
            if (oVar3 == daqVar.h()) {
                this.a.d.C(daqVar);
                this.a.Z(oVar3, uuidN, uuidM);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.haq
    public void b(daq daqVar) throws Throwable {
        if (daqVar == null) {
            return;
        }
        this.a.d.C(daqVar);
        if (com.lifesense.plugin.ble.a.a.o.ReadCharacteristic == daqVar.h()) {
            this.a.t(daqVar);
            return;
        }
        if (com.lifesense.plugin.ble.a.a.o.WriteCharacteristic == daqVar.h()) {
            this.a.D(daqVar);
            return;
        }
        if (com.lifesense.plugin.ble.a.a.o.EnableCharacteristic == daqVar.h()) {
            this.a.x(daqVar);
        } else if (com.lifesense.plugin.ble.a.a.o.DisableCharacteristic == daqVar.h()) {
            this.a.A(daqVar);
        } else if (com.lifesense.plugin.ble.a.a.o.RequestMtu == daqVar.h()) {
            this.a.F(daqVar);
        }
    }
}
