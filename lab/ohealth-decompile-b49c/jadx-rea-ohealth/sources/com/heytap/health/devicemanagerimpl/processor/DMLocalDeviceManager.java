package com.heytap.health.devicemanagerimpl.processor;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.utils.AsyncResultCoroutine;
import com.heytap.health.devicemanager.processor.bean.AboutDeviceInfo;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.rm4;
import com.oplus.aiunit.vision.tr5;
import com.oplus.aiunit.vision.vn0;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.z2h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001+\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00120\u0011¢\u0006\u0004\b\u001f\u0010\u0014J\u001b\u0010!\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r¢\u0006\u0004\b!\u0010\u0010J\u0017\u0010\"\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\"\u0010#R\u001c\u0010(\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010*\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager;", "", "<init>", "()V", "Lcom/heytap/health/base/utils/AsyncResultCoroutine;", "Lcom/oplus/aiunit/vision/vn0;", "u", "()Lcom/heytap/health/base/utils/AsyncResultCoroutine;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceInfo", "", "R", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "", "userDeviceList", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/pp0;", "", "H", "()Lcom/oplus/aiunit/vision/pp0;", "", IDeviceEvent.FLAG_MAC, "J", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/pp0;", "", "z", "Lcom/heytap/health/devicemanager/processor/bean/AboutDeviceInfo;", "aboutDeviceInfo", "M", "(Lcom/heytap/health/devicemanager/processor/bean/AboutDeviceInfo;)V", ExifInterface.LONGITUDE_EAST, "aboutDeviceInfoList", "Q", "v", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/hnh;", "kotlin.jvm.PlatformType", "b", "Lcom/oplus/aiunit/vision/hnh;", "DMSpInstant", "c", "DMAboutDeviceSpInstant", "com/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$b", "d", "Lcom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$b;", "runtimeStateExclusion", "Lcom/google/gson/Gson;", "e", "Lcom/google/gson/Gson;", "localPersistGson", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDMLocalDeviceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DMLocalDeviceManager.kt\ncom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,381:1\n1#2:382\n1869#3,2:383\n*S KotlinDebug\n*F\n+ 1 DMLocalDeviceManager.kt\ncom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager\n*L\n325#1:383,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DMLocalDeviceManager {

    @NotNull
    public static final DMLocalDeviceManager a = new DMLocalDeviceManager();

    /* renamed from: b, reason: from kotlin metadata */
    public static final hnh DMSpInstant = hnh.m("DMDBManager");

    /* renamed from: c, reason: from kotlin metadata */
    public static final hnh DMAboutDeviceSpInstant = hnh.m("DMDBMANAGER_ABOUTDEVICE");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final b runtimeStateExclusion;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Gson localPersistGson;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$a", "Lcom/oplus/aiunit/vision/yv0;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDMLocalDeviceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DMLocalDeviceManager.kt\ncom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$getUserBoundDeviceList$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,381:1\n1869#2,2:382\n*S KotlinDebug\n*F\n+ 1 DMLocalDeviceManager.kt\ncom/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$getUserBoundDeviceList$1$1\n*L\n151#1:382,2\n*E\n"})
    public static final class a extends yv0<List<? extends UserDeviceInfo>> {
        public final /* synthetic */ Function1<Result<? extends List<UserDeviceInfo>>, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Result<? extends List<UserDeviceInfo>>, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<? extends UserDeviceInfo> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            DMLocalDeviceManager.DMSpInstant.D("migrate_db", true);
            List<? extends UserDeviceInfo> list = result;
            if (!list.isEmpty()) {
                DMLocalDeviceManager.DMSpInstant.B("DMLocalDeviceManager", DMLocalDeviceManager.localPersistGson.toJson(result));
            }
            Function1<Result<? extends List<UserDeviceInfo>>, Unit> function1 = this.i;
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(CollectionsKt.toMutableList((Collection) list))));
            Iterator<T> it = result.iterator();
            while (it.hasNext()) {
                rm4.h(jf8.a(), ((UserDeviceInfo) it.next()).getMac()).D0(mqh.d()).c();
            }
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            gp4.b("DMLocalDeviceManager", "getUserBoundDeviceList DB Fail " + e.getMessage());
            Function1<Result<? extends List<UserDeviceInfo>>, Unit> function1 = this.i;
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(new ArrayList())));
        }
    }

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"com/heytap/health/devicemanagerimpl/processor/DMLocalDeviceManager$b", "Lcom/google/gson/ExclusionStrategy;", "Lcom/google/gson/FieldAttributes;", "f", "", "shouldSkipField", "(Lcom/google/gson/FieldAttributes;)Z", "Ljava/lang/Class;", "clazz", "shouldSkipClass", "(Ljava/lang/Class;)Z", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Set;", "skipFields", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ExclusionStrategy {

        /* renamed from: a, reason: from kotlin metadata */
        public final Set<String> skipFields = SetsKt.setOf((Object[]) new String[]{"connectionState", "capacityPercent", "chargeStatus"});

        @Override // com.google.gson.ExclusionStrategy
        public boolean shouldSkipClass(Class<?> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public boolean shouldSkipField(FieldAttributes f) {
            Intrinsics.checkNotNullParameter(f, "f");
            return Intrinsics.areEqual(f.getDeclaringClass(), UserDeviceInfo.class) && this.skipFields.contains(f.getName());
        }
    }

    static {
        b bVar = new b();
        runtimeStateExclusion = bVar;
        Gson gsonCreate = new GsonBuilder().addSerializationExclusionStrategy(bVar).addDeserializationExclusionStrategy(bVar).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        localPersistGson = gsonCreate;
    }

    public static final Unit A(final String str, final Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        a.H().j(new Function1() { // from class: com.oplus.aiunit.vision.ap4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMLocalDeviceManager.B(str, block, (z2h) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit B(final String str, Function1 function1, z2h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (str == null || str.length() == 0) {
            gp4.b("DMLocalDeviceManager", "deleteUserBoundDeviceByMac mac is null or empty");
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
            return Unit.INSTANCE;
        }
        List<? extends UserDeviceInfo> list = (List) it.a(new ArrayList());
        final Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.dp4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DMLocalDeviceManager.C(str, (UserDeviceInfo) obj));
            }
        };
        boolean zRemoveIf = list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.ep4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DMLocalDeviceManager.D(function12, obj);
            }
        });
        DMLocalDeviceManager dMLocalDeviceManager = a;
        dMLocalDeviceManager.V(list);
        dMLocalDeviceManager.v(str);
        gp4.d("DMLocalDeviceManager", "deleteUserBoundDeviceByMac remove " + d7b.a(str) + " done,result:" + zRemoveIf);
        Result.Companion companion2 = Result.INSTANCE;
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.TRUE)));
        return Unit.INSTANCE;
    }

    public static final boolean C(String str, UserDeviceInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return UserDeviceInfo.isSameDevice(it, str);
    }

    public static final boolean D(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit F(final Function1 block) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            final List arrayList = (List) new Gson().fromJson(DMAboutDeviceSpInstant.u("DMLocalDeviceManager", ""), new TypeToken<List<AboutDeviceInfo>>() { // from class: com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager$getAboutDeviceInfoList$1$1$aboutDeviceInfos$1
            }.getType());
            if (arrayList != null) {
                gp4.d("DMLocalDeviceManager", "getAboutDeviceInfoList done " + arrayList.size() + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                arrayList = new ArrayList();
            }
            if (arrayList.isEmpty()) {
                a.H().j(new Function1() { // from class: com.oplus.aiunit.vision.bp4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DMLocalDeviceManager.G(arrayList, block, (z2h) obj);
                    }
                });
            } else {
                block.invoke(Result.m4888boximpl(Result.m4889constructorimpl(arrayList)));
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b("DMLocalDeviceManager", "getAboutDeviceInfoList fail " + thM4892exceptionOrNullimpl.getMessage());
            block.invoke(Result.m4888boximpl(Result.m4889constructorimpl(new ArrayList())));
        }
        return Unit.INSTANCE;
    }

    public static final Unit G(List list, Function1 function1, z2h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<UserDeviceInfo> list2 = (List) it.a(new ArrayList());
        if (!list2.isEmpty()) {
            for (UserDeviceInfo userDeviceInfo : list2) {
                AboutDeviceInfo aboutDeviceInfo = new AboutDeviceInfo();
                aboutDeviceInfo.setDeviceUniqueId(userDeviceInfo.getMac());
                aboutDeviceInfo.setModel(userDeviceInfo.getModel());
                aboutDeviceInfo.setOsVersion(userDeviceInfo.getDeviceOsVersion());
                aboutDeviceInfo.setVersionNumber(userDeviceInfo.getFirmwareVersion());
                aboutDeviceInfo.setImei(userDeviceInfo.getImei());
                aboutDeviceInfo.setSerialNumber(userDeviceInfo.getDeviceSn());
                aboutDeviceInfo.setBluetoothAddress(userDeviceInfo.getMac());
                list.add(aboutDeviceInfo);
            }
            gp4.a("DMLocalDeviceManager", "getAboutDeviceInfoList cache is empty,getUserBoundDeviceList");
            a.Q(list);
        }
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(list)));
        return Unit.INSTANCE;
    }

    public static final Unit I(Function1 block) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        hnh hnhVar = DMSpInstant;
        if (hnhVar.h("migrate_db", false)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                long jCurrentTimeMillis = System.currentTimeMillis();
                List arrayList = (List) localPersistGson.fromJson(hnhVar.u("DMLocalDeviceManager", ""), new TypeToken<List<UserDeviceInfo>>() { // from class: com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager$getUserBoundDeviceList$1$2$1
                }.getType());
                if (arrayList != null) {
                    gp4.d("DMLocalDeviceManager", "getUserBoundDeviceList done " + arrayList.size() + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                } else {
                    arrayList = new ArrayList();
                }
                objM4889constructorimpl = Result.m4889constructorimpl(arrayList);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b("DMLocalDeviceManager", "getUserBoundDeviceList fail " + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = new ArrayList();
            }
            List<UserDeviceInfo> list = (List) objM4889constructorimpl;
            tr5.a.e(list);
            block.invoke(Result.m4888boximpl(Result.m4889constructorimpl(list)));
        } else {
            rm4.m(jf8.a()).D0(mqh.d()).subscribe(new a(block));
        }
        return Unit.INSTANCE;
    }

    public static final Unit K(final String str, final Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (str != null && str.length() != 0) {
            a.H().j(new Function1() { // from class: com.oplus.aiunit.vision.cp4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DMLocalDeviceManager.L(str, block, (z2h) obj);
                }
            });
            return Unit.INSTANCE;
        }
        gp4.b("DMLocalDeviceManager", "getUserBoundDeviceListByMac mac is null or empty");
        block.invoke(Result.m4888boximpl(Result.m4889constructorimpl(null)));
        return Unit.INSTANCE;
    }

    public static final Unit L(String str, Function1 function1, z2h it) {
        Object next;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = ((Iterable) it.a(new ArrayList())).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (UserDeviceInfo.isSameDevice((UserDeviceInfo) next, str)) {
                break;
            }
        }
        UserDeviceInfo userDeviceInfo = (UserDeviceInfo) next;
        if (userDeviceInfo == null) {
            gp4.b("DMLocalDeviceManager", "getUserBoundDeviceListByMac not find " + d7b.a(str));
        }
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(userDeviceInfo)));
        return Unit.INSTANCE;
    }

    public static final Unit N(final AboutDeviceInfo aboutDeviceInfo, z2h it) {
        Object next;
        Intrinsics.checkNotNullParameter(it, "it");
        List<? extends AboutDeviceInfo> list = (List) it.a(new ArrayList());
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (Intrinsics.areEqual(aboutDeviceInfo.getDeviceUniqueId(), ((AboutDeviceInfo) next).getDeviceUniqueId())) {
                break;
            }
        }
        if (((AboutDeviceInfo) next) != null) {
            gp4.d("DMLocalDeviceManager", "saveAboutDeviceInfo find " + d7b.a(aboutDeviceInfo.getDeviceUniqueId()) + ",update");
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.uo4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DMLocalDeviceManager.O(aboutDeviceInfo, (AboutDeviceInfo) obj));
                }
            };
            list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.vo4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return DMLocalDeviceManager.P(function1, obj);
                }
            });
            list.add(aboutDeviceInfo);
        } else {
            gp4.d("DMLocalDeviceManager", "saveAboutDeviceInfo not find " + d7b.a(aboutDeviceInfo.getDeviceUniqueId()) + ",insert");
            list.add(aboutDeviceInfo);
        }
        a.Q(list);
        return Unit.INSTANCE;
    }

    public static final boolean O(AboutDeviceInfo aboutDeviceInfo, AboutDeviceInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(aboutDeviceInfo.getDeviceUniqueId(), it.getDeviceUniqueId());
    }

    public static final boolean P(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit S(final UserDeviceInfo userDeviceInfo, z2h it) {
        Object next;
        Intrinsics.checkNotNullParameter(it, "it");
        List<? extends UserDeviceInfo> list = (List) it.a(new ArrayList());
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (UserDeviceInfo.isSameDevice((UserDeviceInfo) next, userDeviceInfo)) {
                break;
            }
        }
        if (((UserDeviceInfo) next) != null) {
            gp4.d("DMLocalDeviceManager", "saveUserBoundDevice find " + d7b.a(userDeviceInfo.getMac()) + ",update");
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.oo4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DMLocalDeviceManager.T(userDeviceInfo, (UserDeviceInfo) obj));
                }
            };
            list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.po4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return DMLocalDeviceManager.U(function1, obj);
                }
            });
            list.add(userDeviceInfo);
        } else {
            gp4.d("DMLocalDeviceManager", "saveUserBoundDevice not find " + d7b.a(userDeviceInfo.getMac()) + ",insert");
            list.add(userDeviceInfo);
        }
        a.V(list);
        return Unit.INSTANCE;
    }

    public static final boolean T(UserDeviceInfo userDeviceInfo, UserDeviceInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return UserDeviceInfo.isSameDevice(it, userDeviceInfo);
    }

    public static final boolean U(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit w(final String str, z2h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<? extends AboutDeviceInfo> list = (List) it.a(new ArrayList());
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.so4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DMLocalDeviceManager.x(str, (AboutDeviceInfo) obj));
            }
        };
        boolean zRemoveIf = list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.to4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DMLocalDeviceManager.y(function1, obj);
            }
        });
        a.Q(list);
        gp4.d("DMLocalDeviceManager", "deleteAboutDeviceInfoByMac remove " + d7b.a(str) + " done,result:" + zRemoveIf);
        return Unit.INSTANCE;
    }

    public static final boolean x(String str, AboutDeviceInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getDeviceUniqueId(), str);
    }

    public static final boolean y(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    public final synchronized pp0<List<AboutDeviceInfo>> E() {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.yo4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMLocalDeviceManager.F((Function1) obj);
            }
        });
    }

    @NotNull
    public final synchronized pp0<List<UserDeviceInfo>> H() {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.xo4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMLocalDeviceManager.I((Function1) obj);
            }
        });
    }

    @NotNull
    public final pp0<UserDeviceInfo> J(@Nullable final String mac) {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.wo4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMLocalDeviceManager.K(mac, (Function1) obj);
            }
        });
    }

    public final synchronized void M(@NotNull final AboutDeviceInfo aboutDeviceInfo) {
        Intrinsics.checkNotNullParameter(aboutDeviceInfo, "aboutDeviceInfo");
        E().j(new Function1() { // from class: com.oplus.aiunit.vision.ro4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMLocalDeviceManager.N(aboutDeviceInfo, (z2h) obj);
            }
        });
    }

    public final synchronized void Q(@NotNull List<? extends AboutDeviceInfo> aboutDeviceInfoList) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(aboutDeviceInfoList, "aboutDeviceInfoList");
        try {
            Result.Companion companion = Result.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            DMAboutDeviceSpInstant.B("DMLocalDeviceManager", new Gson().toJson(aboutDeviceInfoList));
            gp4.d("DMLocalDeviceManager", "saveAboutDeviceInfoList done cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b("DMLocalDeviceManager", "saveAboutDeviceInfoList fail " + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    public final synchronized void R(@NotNull final UserDeviceInfo userDeviceInfo) {
        Intrinsics.checkNotNullParameter(userDeviceInfo, "userDeviceInfo");
        H().j(new Function1() { // from class: com.oplus.aiunit.vision.zo4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMLocalDeviceManager.S(userDeviceInfo, (z2h) obj);
            }
        });
    }

    public final synchronized void V(@NotNull List<? extends UserDeviceInfo> userDeviceList) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(userDeviceList, "userDeviceList");
        try {
            Result.Companion companion = Result.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            DMSpInstant.B("DMLocalDeviceManager", localPersistGson.toJson(CollectionsKt.sorted(userDeviceList)));
            gp4.d("DMLocalDeviceManager", "saveUserDeviceList done cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b("DMLocalDeviceManager", "saveUserDeviceList fail " + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final AsyncResultCoroutine<vn0> u() {
        return new AsyncResultCoroutine<>(null, new DMLocalDeviceManager$asyncGetUserBoundDeviceListAndSupportModels$1(null), 1, 0 == true ? 1 : 0);
    }

    public final synchronized void v(@Nullable final String mac) {
        if (mac != null) {
            if (mac.length() != 0) {
                E().j(new Function1() { // from class: com.oplus.aiunit.vision.qo4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DMLocalDeviceManager.w(mac, (z2h) obj);
                    }
                });
                return;
            }
        }
        gp4.b("DMLocalDeviceManager", "deleteAboutDeviceInfoByMac mac is null or empty");
    }

    @NotNull
    public final synchronized pp0<Boolean> z(@Nullable final String mac) {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.no4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DMLocalDeviceManager.A(mac, (Function1) obj);
            }
        });
    }
}
