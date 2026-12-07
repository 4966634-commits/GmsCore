package org.microg.gms.wearable;

// Wear OS 5+ may require EncryptionHandshake / UKEY2 before or after Connect on RFCOMM
// (see microg/GmsCore#4068 / #4071, Tallis #4012). SmartDevice Ukey2 lives in
// org.microg.gms.smartdevice — not yet wired to BluetoothWearableConnection.

public class A2AEncryption {
    private static final String TAG = "WearA2AEncryption";

    public static final byte[] CONFIRM = {67, 79, 78, 70, 73, 82, 77};
    public static final byte[] CLIENT = {67, 76, 73, 69, 78, 84};
    public static final byte[] SERVER = {83, 69, 82, 86, 69, 82};
    private static final byte[] RESUME = {82, 69, 83, 85, 77, 69};
}
