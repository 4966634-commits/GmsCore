package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public class xaq {
    public List a = new ArrayList();
    public Queue b = new LinkedList();
    public Queue c = new LinkedList();
    public Queue d = new LinkedList();
    public Queue e = new LinkedList();
    public boolean f;

    public xaq(List list) {
        this.f = c(list);
    }

    public List a() {
        return this.a;
    }

    public void b(Queue queue) {
        this.d = queue;
    }

    public final boolean c(List list) {
        boolean z = false;
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BluetoothGattService bluetoothGattService = (BluetoothGattService) it.next();
                if (n6q.o().x(bluetoothGattService.getUuid()) || p9q.d.equals(bluetoothGattService.getUuid())) {
                    if (bluetoothGattService.getUuid() != null) {
                        this.a.add(bluetoothGattService.getUuid());
                    }
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                        this.e.add(bluetoothGattCharacteristic);
                        if (zaq.d(bluetoothGattCharacteristic)) {
                            this.b.add(bluetoothGattCharacteristic);
                        }
                        if (zaq.e(bluetoothGattCharacteristic)) {
                            this.c.add(bluetoothGattCharacteristic);
                        }
                        if (bluetoothGattCharacteristic.getDescriptors() != null) {
                            Iterator<BluetoothGattDescriptor> it2 = bluetoothGattCharacteristic.getDescriptors().iterator();
                            while (it2.hasNext()) {
                                if (it2.next().getUuid().equals(p9q.p) && zaq.f(bluetoothGattCharacteristic)) {
                                    this.d.add(bluetoothGattCharacteristic);
                                }
                                z = true;
                            }
                        }
                    }
                }
            }
        }
        return z;
    }

    public Queue d() {
        return this.b;
    }

    public Queue e() {
        return this.c;
    }

    public Queue f() {
        return this.d;
    }

    public boolean g() {
        return this.f;
    }

    public Queue h() {
        return this.e;
    }

    public boolean i() {
        Queue queue = this.b;
        return (queue == null || queue.size() == 0) ? false : true;
    }

    public boolean j() {
        Queue queue = this.d;
        return (queue == null || queue.size() == 0) ? false : true;
    }

    public String toString() {
        return "IBGattService [gattServices=" + this.a + ", readCharacteristics=" + this.b + ", writeCharacteristics=" + this.c + ", enableCharacteristics=" + this.d + ", isDiscoveredSucceed=" + this.f + "]";
    }
}
