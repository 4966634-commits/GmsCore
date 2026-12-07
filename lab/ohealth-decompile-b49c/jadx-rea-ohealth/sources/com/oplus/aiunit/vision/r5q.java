package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSProtocolType;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes7.dex */
public final class r5q {
    public static Queue a() {
        LinkedList linkedList = new LinkedList();
        v6q v6qVar = new v6q(com.lifesense.plugin.ble.device.proto.a.CONNECT_DEVICE, null);
        v6q v6qVar2 = new v6q(com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS, null);
        v6q v6qVar3 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_START_DFU_COMMAND, null);
        v6q v6qVar4 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_IMAGE_SIZE_COMMAND, null);
        v6q v6qVar5 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_INIT_DFU_COMMAND, null);
        v6q v6qVar6 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_RECEIVE_FIRMWARE_IMAGE_COMMAND, null);
        v6q v6qVar7 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_VALIDATE_FIRMWARE_COMMAND, null);
        v6q v6qVar8 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_ACTIVATE_AND_RESET_COMMAND, null);
        v6q v6qVar9 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE, null);
        v6q v6qVar10 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA, null);
        linkedList.add(v6qVar);
        linkedList.add(v6qVar2);
        linkedList.add(v6qVar3);
        linkedList.add(v6qVar4);
        linkedList.add(v6qVar5);
        linkedList.add(v6qVar6);
        linkedList.add(v6qVar9);
        linkedList.add(v6qVar7);
        linkedList.add(v6qVar8);
        linkedList.add(v6qVar10);
        return linkedList;
    }

    public static Queue b(LSDeviceInfo lSDeviceInfo) {
        if (lSDeviceInfo == null || lSDeviceInfo.getProtocolType() == null || lSDeviceInfo.getProtocolType().length() == 0) {
            m5q.c(null, "failed to get data sync protocol stack,info invalid...", 1);
            return null;
        }
        if (LSProtocolType.A5.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType())) {
            return f();
        }
        return null;
    }

    public static Queue c(LSProtocolType lSProtocolType) {
        if (LSProtocolType.WechatActivityTracker == lSProtocolType) {
            LinkedList linkedList = new LinkedList();
            v6q v6qVar = new v6q(com.lifesense.plugin.ble.device.proto.a.READ_DEVICE_INFO, null);
            v6q v6qVar2 = new v6q(com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS, null);
            v6q v6qVar3 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE_FOR_WECHAT, null);
            v6q v6qVar4 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_INIT_RESPONSE_FOR_WECHAT, null);
            v6q v6qVar5 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA, null);
            linkedList.add(v6qVar);
            linkedList.add(v6qVar2);
            linkedList.add(v6qVar3);
            linkedList.add(v6qVar4);
            linkedList.add(v6qVar5);
            return linkedList;
        }
        if (LSProtocolType.WechatCallAT == lSProtocolType) {
            LinkedList linkedList2 = new LinkedList();
            v6q v6qVar6 = new v6q(com.lifesense.plugin.ble.device.proto.a.READ_DEVICE_INFO, null);
            v6q v6qVar7 = new v6q(com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS, null);
            v6q v6qVar8 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_SEND_CALL_MESSAGE, null);
            linkedList2.add(v6qVar6);
            linkedList2.add(v6qVar7);
            linkedList2.add(v6qVar8);
            return linkedList2;
        }
        if (LSProtocolType.A5 != lSProtocolType) {
            return null;
        }
        LinkedList linkedList3 = new LinkedList();
        v6q v6qVar9 = new v6q(com.lifesense.plugin.ble.device.proto.a.READ_DEVICE_INFO, null);
        v6q v6qVar10 = new v6q(com.lifesense.plugin.ble.device.proto.a.RESET_MTU, null);
        v6q v6qVar11 = new v6q(com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS, null);
        v6q v6qVar12 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE, null);
        v6q v6qVar13 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA, null);
        linkedList3.add(v6qVar9);
        linkedList3.add(v6qVar10);
        linkedList3.add(v6qVar11);
        linkedList3.add(v6qVar12);
        linkedList3.add(v6qVar13);
        return linkedList3;
    }

    public static Queue d() {
        LinkedList linkedList = new LinkedList();
        v6q v6qVar = new v6q(com.lifesense.plugin.ble.device.proto.a.CONNECT_DEVICE, null);
        v6q v6qVar2 = new v6q(com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS, null);
        v6q v6qVar3 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE_FOR_WECHAT, null);
        v6q v6qVar4 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_MODE_TO_DEVICE, null);
        v6q v6qVar5 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_FILE_HEADER, null);
        v6q v6qVar6 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE, null);
        v6q v6qVar7 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND, null);
        v6q v6qVar8 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND, null);
        v6q v6qVar9 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_START_UPGRADING_NOTIFY_COMMAND, null);
        v6q v6qVar10 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA, null);
        linkedList.add(v6qVar);
        linkedList.add(v6qVar2);
        linkedList.add(v6qVar3);
        linkedList.add(v6qVar4);
        linkedList.add(v6qVar5);
        linkedList.add(v6qVar6);
        linkedList.add(v6qVar7);
        linkedList.add(v6qVar8);
        linkedList.add(v6qVar9);
        linkedList.add(v6qVar10);
        return linkedList;
    }

    public static Queue e() {
        LinkedList linkedList = new LinkedList();
        v6q v6qVar = new v6q(com.lifesense.plugin.ble.device.proto.a.CONNECT_DEVICE, null);
        v6q v6qVar2 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_MODE_TO_DEVICE, null);
        v6q v6qVar3 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_FILE_HEADER, null);
        v6q v6qVar4 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE, null);
        v6q v6qVar5 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND, null);
        v6q v6qVar6 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND, null);
        v6q v6qVar7 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_START_UPGRADING_NOTIFY_COMMAND, null);
        v6q v6qVar8 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA, null);
        linkedList.add(v6qVar);
        linkedList.add(v6qVar2);
        linkedList.add(v6qVar3);
        linkedList.add(v6qVar4);
        linkedList.add(v6qVar5);
        linkedList.add(v6qVar6);
        linkedList.add(v6qVar7);
        linkedList.add(v6qVar8);
        return linkedList;
    }

    public static Queue f() {
        LinkedList linkedList = new LinkedList();
        v6q v6qVar = new v6q(com.lifesense.plugin.ble.device.proto.a.CONNECT_DEVICE, null);
        v6q v6qVar2 = new v6q(com.lifesense.plugin.ble.device.proto.a.READ_DEVICE_INFO, null);
        v6q v6qVar3 = new v6q(com.lifesense.plugin.ble.device.proto.a.RESET_MTU, null);
        v6q v6qVar4 = new v6q(com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS, null);
        v6q v6qVar5 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE, null);
        v6q v6qVar6 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA, null);
        linkedList.add(v6qVar);
        linkedList.add(v6qVar2);
        linkedList.add(v6qVar3);
        linkedList.add(v6qVar4);
        linkedList.add(v6qVar5);
        linkedList.add(v6qVar6);
        return linkedList;
    }
}
