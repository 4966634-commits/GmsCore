package com.heytap.accessory.pair.provider.bleserver.utils;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattServer;
import com.heytap.accessory.pair.common.CoreConstants;
import com.heytap.accessory.pair.logging.PairLog;
import com.heytap.accessory.pair.logging.SensitiveLogUtils;
import com.oplus.aiunit.vision.iw8;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes8.dex */
public class BleServerDataSender {
    private static final String TAG = "BleServerDataSender";
    private static volatile BleServerDataSender sInstance;
    private BluetoothGattServer mBluetoothGattServer;
    private ExecutorService mExecutorService;
    private LinkedBlockingQueue<SendingTask> mQueue = new LinkedBlockingQueue<>(10);

    public class SendingTask {
        BluetoothDevice mDevice;
        boolean mNeedConfirm;
        BluetoothGattCharacteristic mNotifyCharacteristic;

        public SendingTask(BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z) {
            this.mDevice = bluetoothDevice;
            this.mNotifyCharacteristic = bluetoothGattCharacteristic;
            this.mNeedConfirm = z;
        }
    }

    private BleServerDataSender() {
    }

    public static BleServerDataSender getInstance() {
        if (sInstance == null) {
            synchronized (BleServerDataSender.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BleServerDataSender();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSend$0() throws InterruptedException {
        try {
            PairLog.d(TAG, "current mQueue size:" + this.mQueue.size());
            SendingTask sendingTaskTake = this.mQueue.take();
            PairLog.d(TAG, "get task and send.left:" + this.mQueue.size());
            BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(sendingTaskTake.mDevice.getAddress());
            PairLog.d(TAG, "current send uuid:" + sendingTaskTake.mNotifyCharacteristic.getUuid().toString());
            PairLog.d(TAG, "notifyCharacteristicChanged res: " + this.mBluetoothGattServer.notifyCharacteristicChanged(remoteDevice, sendingTaskTake.mNotifyCharacteristic, true) + ", btDevice: " + SensitiveLogUtils.toHiddenIfNeed(sendingTaskTake.mDevice.getAddress()));
        } catch (InterruptedException e) {
            PairLog.w(TAG, "startSend: error " + e);
        }
    }

    public void addSendingTask(BluetoothDevice bluetoothDevice, int i, byte[] bArr, boolean z) throws InterruptedException {
        BluetoothGattCharacteristic characteristic = 1 == i ? this.mBluetoothGattServer.getService(CoreConstants.UUID_SERVICE_FAST_PAIR).getCharacteristic(CoreConstants.UUID_CHARACTERISTIC_INITIALIZATION) : (3 == i || 17 == i || 19 == i || 34 == i) ? this.mBluetoothGattServer.getService(CoreConstants.UUID_SERVICE_FAST_PAIR).getCharacteristic(CoreConstants.UUID_CHARACTERISTIC_KEY_BASED_PAIRING) : 5 == i ? this.mBluetoothGattServer.getService(CoreConstants.UUID_SERVICE_FAST_PAIR).getCharacteristic(CoreConstants.UUID_CHARACTERISTIC_AUTHENTICATION) : 7 == i ? this.mBluetoothGattServer.getService(CoreConstants.UUID_SERVICE_FAST_PAIR).getCharacteristic(CoreConstants.UUID_CHARACTERISTIC_BLUETOOTH_BOND) : 9 == i ? this.mBluetoothGattServer.getService(CoreConstants.UUID_SERVICE_FAST_PAIR).getCharacteristic(CoreConstants.UUID_CHARACTERISTIC_WIFI_DIRECT_CONNECTING) : (21 == i || 22 == i) ? this.mBluetoothGattServer.getService(CoreConstants.UUID_SERVICE_FAST_PAIR).getCharacteristic(CoreConstants.UUID_CHARACTERISTIC_P2P_FOR_PC) : 13 == i ? this.mBluetoothGattServer.getService(CoreConstants.UUID_SERVICE_FAST_PAIR).getCharacteristic(CoreConstants.UUID_CHARACTERISTIC_KSC_GENERATING) : null;
        if (characteristic == null) {
            PairLog.e(TAG, "addSendingTask failed, respType: " + i);
            return;
        }
        characteristic.setValue(bArr);
        try {
            this.mQueue.put(new SendingTask(bluetoothDevice, characteristic, z));
        } catch (InterruptedException e) {
            PairLog.w(TAG, "addSendingTask: error " + e);
        }
    }

    public void clean() {
        this.mBluetoothGattServer = null;
    }

    public void init(BluetoothGattServer bluetoothGattServer) {
        this.mBluetoothGattServer = bluetoothGattServer;
        this.mExecutorService = iw8.e(TAG);
    }

    public void startSend() {
        this.mExecutorService.submit(new Runnable() { // from class: com.oplus.aiunit.vision.bo1
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                this.i.lambda$startSend$0();
            }
        });
    }
}
