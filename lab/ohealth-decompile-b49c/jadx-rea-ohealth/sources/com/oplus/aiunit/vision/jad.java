package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.accessorymanager.AccessoryManager;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/jad;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/heytap/accessory/accessorymanager/AccessoryManager;", "accessoryManager", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/accessory/accessorymanager/AccessoryManager;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "c", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "", "b", "(Ljava/lang/String;)I", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "I", "preRole", "", "d", "Ljava/util/Map;", "roleMap", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOafRoleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OafRoleManager.kt\ncom/heytap/health/oaf/OafRoleManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1761#2,3:85\n1761#2,3:88\n1761#2,3:91\n*S KotlinDebug\n*F\n+ 1 OafRoleManager.kt\ncom/heytap/health/oaf/OafRoleManager\n*L\n32#1:85,3\n38#1:88,3\n44#1:91,3\n*E\n"})
/* loaded from: classes10.dex */
public final class jad {

    @NotNull
    public static final jad a = new jad();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "OafRoleManager";

    /* renamed from: c, reason: from kotlin metadata */
    public static int preRole = -1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Integer> roleMap = new LinkedHashMap();

    public final void a(@NotNull String mac, @NotNull AccessoryManager accessoryManager) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(accessoryManager, "accessoryManager");
        Integer num = roleMap.get(mac);
        int iIntValue = num != null ? num.intValue() : 1;
        if (!accessoryManager.isSupportDynamicRegisterAgent()) {
            r6p.k(TAG, "dynamicRegisterProfiles role:" + iIntValue + " , not support");
            return;
        }
        List<ServiceProfile> localRegisteredProfile = accessoryManager.getLocalRegisteredProfile();
        int size = localRegisteredProfile.size();
        if (iIntValue == preRole) {
            Intrinsics.checkNotNull(localRegisteredProfile);
            List<ServiceProfile> list = localRegisteredProfile;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String id = ((ServiceProfile) it.next()).getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    if (StringsKt.contains$default((CharSequence) id, (CharSequence) "notification", false, 2, (Object) null)) {
                        r6p.k(TAG, "dynamicRegisterProfiles role:" + iIntValue + " , role no change");
                        return;
                    }
                }
            }
        }
        List<PeerAccessory> connectedAccessories = accessoryManager.getConnectedAccessories();
        Intrinsics.checkNotNullExpressionValue(connectedAccessories, "getConnectedAccessories(...)");
        List<PeerAccessory> list2 = connectedAccessories;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((PeerAccessory) it2.next()).getAddress(), mac)) {
                    Intrinsics.checkNotNull(localRegisteredProfile);
                    List<ServiceProfile> list3 = localRegisteredProfile;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator<T> it3 = list3.iterator();
                        while (it3.hasNext()) {
                            String id2 = ((ServiceProfile) it3.next()).getId();
                            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                            if (StringsKt.contains$default((CharSequence) id2, (CharSequence) (iIntValue == 2 ? "notification" : "health2"), false, 2, (Object) null)) {
                                r6p.d(TAG, "already connected, ignore dynamic registeredProfile ");
                                preRole = iIntValue;
                                return;
                            }
                        }
                    }
                }
            }
        }
        String str = TAG;
        r6p.k(str, "dynamicRegisterProfiles role:" + iIntValue + " , profiles->" + size);
        if (iIntValue == 1) {
            boolean zUnRegisterServiceProfile = accessoryManager.unRegisterServiceProfile();
            r6p.k(str, "dynamicRegisterProfiles preRole:" + preRole + " SECONDARY-PRIMARY->unRegisterServiceProfile => " + zUnRegisterServiceProfile);
            accessoryManager.registerServiceProfile(y6h.d().b());
            r6p.k(str, "dynamicRegisterProfiles preRole:" + preRole + " SECONDARY-PRIMARY->" + d7b.a(mac) + " => " + size);
        } else {
            boolean zUnRegisterServiceProfile2 = accessoryManager.unRegisterServiceProfile();
            r6p.k(str, "dynamicRegisterProfiles preRole:" + preRole + " PRIMARY-SECONDARY->unRegisterServiceProfile => " + zUnRegisterServiceProfile2);
            accessoryManager.registerServiceProfile(y6h.d().c());
            r6p.k(str, "dynamicRegisterProfiles preRole:" + preRole + " PRIMARY-SECONDARY->" + d7b.a(mac) + " => " + size);
        }
        preRole = iIntValue;
    }

    public final int b(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Integer num = roleMap.get(mac);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public final void c(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        roleMap.put(node.getNodeId(), Integer.valueOf(node.getRole()));
    }
}
