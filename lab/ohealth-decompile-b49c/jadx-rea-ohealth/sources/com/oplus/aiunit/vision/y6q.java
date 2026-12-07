package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes7.dex */
public class y6q extends Handler {
    public final /* synthetic */ p6q a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6q(p6q p6qVar, Looper looper) {
        super(looper);
        this.a = p6qVar;
    }

    public final void a(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt != null) {
            try {
                if (bluetoothGatt.getDevice() != null) {
                    String address = bluetoothGatt.getDevice().getAddress();
                    String str = "disconnect done,obj=" + d5q.d(bluetoothGatt) + "; device=[" + address + "]";
                    p6q p6qVar = this.a;
                    p6qVar.m(p6qVar.i(address, str, com.lifesense.plugin.ble.b.a.a.Cancel_Connection, null, true));
                    return;
                }
            } catch (Exception unused) {
                p6q p6qVar2 = this.a;
                p6qVar2.m(p6qVar2.i(null, "cancel connection has exception...", com.lifesense.plugin.ble.b.a.a.Cancel_Connection, null, true));
                return;
            }
        }
        String str2 = "disconnect done,obj=" + d5q.d(bluetoothGatt);
        p6q p6qVar3 = this.a;
        p6qVar3.m(p6qVar3.i(null, str2, com.lifesense.plugin.ble.b.a.a.Cancel_Connection, null, true));
    }

    public final void b(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt != null) {
            try {
                if (bluetoothGatt.getDevice() != null) {
                    String address = bluetoothGatt.getDevice().getAddress();
                    String str = "close done,obj=" + d5q.d(bluetoothGatt) + "; device[" + address + "]";
                    p6q p6qVar = this.a;
                    p6qVar.m(p6qVar.i(address, str, com.lifesense.plugin.ble.b.a.a.Close_Gatt, null, true));
                    return;
                }
            } catch (Exception unused) {
                p6q p6qVar2 = this.a;
                p6qVar2.m(p6qVar2.i(null, "close gatt has exception...", com.lifesense.plugin.ble.b.a.a.Close_Gatt, null, true));
                return;
            }
        }
        String str2 = "close done,obj=" + d5q.d(bluetoothGatt) + "; device=null";
        p6q p6qVar3 = this.a;
        p6qVar3.m(p6qVar3.i(null, str2, com.lifesense.plugin.ble.b.a.a.Close_Gatt, null, true));
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj;
        if (message == null) {
            p6q p6qVar = this.a;
            p6qVar.m(p6qVar.j(null, "failed to handle gatt message,no message...", com.lifesense.plugin.ble.b.a.a.Program_Exception, null, true));
            return;
        }
        try {
            int i = message.arg1;
            if (i == 1) {
                this.a.t((a5q) message.obj);
                return;
            }
            if (i == 3) {
                ((BluetoothGatt) message.obj).discoverServices();
                return;
            }
            if (i == 4) {
                BluetoothGatt bluetoothGatt = (BluetoothGatt) message.obj;
                bluetoothGatt.disconnect();
                a(bluetoothGatt);
                return;
            }
            if (i == 5) {
                qo8 qo8Var = (qo8) message.obj;
                BluetoothGatt bluetoothGattB = qo8Var.b();
                String strD = qo8Var.d();
                bluetoothGattB.close();
                b(bluetoothGattB);
                this.a.r.d(strD, true);
                return;
            }
            if (i == 7 && (obj = message.obj) != null && (obj instanceof BluetoothGatt)) {
                BluetoothGatt bluetoothGatt2 = (BluetoothGatt) obj;
                String str = "init gatt reconnect:" + d5q.d(bluetoothGatt2) + "; device=" + bluetoothGatt2.getDevice() + "; status=" + bluetoothGatt2.connect();
                p6q p6qVar2 = this.a;
                p6qVar2.m(p6qVar2.j(null, str, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
            }
        } catch (Exception unused) {
            String str2 = "failed to handle gatt message,has exception:" + message.arg1 + "; obj=" + message.obj;
            p6q p6qVar3 = this.a;
            p6qVar3.m(p6qVar3.j(null, str2, com.lifesense.plugin.ble.b.a.a.Program_Exception, null, true));
        }
    }
}
