package com.oplus.aiunit.vision;

import com.platform.account.third.api.ThirdOauthType;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class ag0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Map<ThirdOauthType, Class<jx9>> map) {
        EnumMap enumMap = new EnumMap(ThirdOauthType.class);
        enumMap.put((EnumMap) ThirdOauthType.WEI_XIN, (ThirdOauthType) "com.platform.account.third.weixin.WxThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.KOU_KOU, (ThirdOauthType) "com.platform.account.third.koukou.KouKouThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.FB, (ThirdOauthType) "com.platform.account.third.lianshu.FBThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.GG, (ThirdOauthType) "com.platform.account.third.gg.GGThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.LN, (ThirdOauthType) "com.platform.account.third.ln.LineThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.MOBILE_CT, (ThirdOauthType) "com.platform.account.third.ct.CtTrafficThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.MOBILE_CM, (ThirdOauthType) "com.platform.account.third.ct.CtTrafficThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.MOBILE_CU, (ThirdOauthType) "com.platform.account.third.cu.CuTrafficThirdOauth");
        enumMap.put((EnumMap) ThirdOauthType.WB_CLOUD_FACE, (ThirdOauthType) "com.platform.account.third.face.WbCloudFaceOauth");
        enumMap.put((EnumMap) ThirdOauthType.W_AUTH, (ThirdOauthType) "com.platform.account.third.wauth.WauthThirdOauth");
        for (Map.Entry entry : enumMap.entrySet()) {
            try {
                map.put((ThirdOauthType) entry.getKey(), Class.forName((String) entry.getValue()));
            } catch (Exception e) {
                e2b.a("init api error msg: " + e.getMessage());
            }
        }
    }
}
