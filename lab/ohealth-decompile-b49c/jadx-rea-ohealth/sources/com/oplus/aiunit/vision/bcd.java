package com.oplus.aiunit.vision;

import android.util.Base64;
import com.google.protobuf.ByteString;
import com.heytap.wearable.oaf.proto.OafRecorder$DeviceRecode;
import com.heytap.wearable.oaf.proto.OafRecorder$NodeRecode;
import com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecorde;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;

/* loaded from: classes10.dex */
public class bcd {
    public static String a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return Base64.encodeToString(OafRecorder$OAFKscRecorde.newBuilder().setRemoteDeviceId(ByteString.copyFrom(bArr)).setLocalDeviceId(ByteString.copyFrom(bArr2)).setKscAlias(ByteString.copyFrom(bArr3)).setKsc(ByteString.copyFrom(bArr4)).build().toByteArray(), 2);
    }

    public static OafRecorder$OAFKscRecorde b(String str) {
        try {
            return OafRecorder$OAFKscRecorde.parseFrom(Base64.decode(str.replace("\n", ""), 2));
        } catch (Exception e) {
            r6p.b("ObjectConvert", "getOAFRecodeFromKey: ex " + e);
            return null;
        }
    }

    public static Node c(String str, String str2, int i, String str3, boolean z, boolean z2) {
        int i2 = (z && z2) ? 2 : 3;
        int i3 = (!z || z2) ? 3 : 2;
        Node node = new Node(str3);
        node.setDisplayName(str2);
        Module module = new Module();
        module.setMacAddress(str);
        module.setNodeId(str3);
        module.setConnectionType(i);
        module.setState(i2);
        node.setMainModule(module);
        if (!z2) {
            Module module2 = new Module();
            module2.setMacAddress(str);
            module2.setNodeId(str3);
            module2.setConnectionType(i);
            module2.setState(i3);
            node.setStubModule(module2);
        }
        return node;
    }

    public static OafRecorder$DeviceRecode d(OafRecorder$NodeRecode.Builder builder) {
        OafRecorder$DeviceRecode.Builder builderNewBuilder = OafRecorder$DeviceRecode.newBuilder();
        if (builder != null) {
            builderNewBuilder.setNodeRecode(builder);
        }
        return builderNewBuilder.build();
    }
}
