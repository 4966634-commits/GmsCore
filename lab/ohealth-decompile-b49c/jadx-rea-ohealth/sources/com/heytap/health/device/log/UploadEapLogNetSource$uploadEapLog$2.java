package com.heytap.health.device.log;

import android.os.Build;
import android.text.TextUtils;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.ded;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import oi.b;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.log.UploadEapLogNetSource$uploadEapLog$2", f = "UploadEapLog.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {127, 80, 81}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "deviceInfo", "$this$forEach$iv", "element$iv", "it", "files", "$i$f$withLock", "$i$a$-withLock$default-UploadEapLogNetSource$uploadEapLog$2$1", "$i$a$-forEach-UploadEapLogNetSource$uploadEapLog$2$1$1", "$i$f$forEach", Constant.FILE_SIZE, "$this$withLock_u24default$iv", "deviceInfo", "$this$forEach$iv", "element$iv", "it", "fileKey", "files", "$i$f$withLock", "$i$a$-withLock$default-UploadEapLogNetSource$uploadEapLog$2$1", "$i$a$-forEach-UploadEapLogNetSource$uploadEapLog$2$1$1", "$i$f$forEach", Constant.FILE_SIZE}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "J$0"})
@SourceDebugExtension({"SMAP\nUploadEapLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UploadEapLog.kt\ncom/heytap/health/device/log/UploadEapLogNetSource$uploadEapLog$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n116#2,8:122\n125#2,2:135\n3829#3:130\n4344#3,2:131\n1869#4,2:133\n*S KotlinDebug\n*F\n+ 1 UploadEapLog.kt\ncom/heytap/health/device/log/UploadEapLogNetSource$uploadEapLog$2\n*L\n73#1:122,8\n73#1:135,2\n76#1:130\n76#1:131,2\n78#1:133,2\n*E\n"})
/* loaded from: classes10.dex */
public final class UploadEapLogNetSource$uploadEapLog$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $dir;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadEapLogNetSource$uploadEapLog$2(String str, Continuation<? super UploadEapLogNetSource$uploadEapLog$2> continuation) {
        super(2, continuation);
        this.$dir = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadEapLogNetSource$uploadEapLog$2(this.$dir, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|115|(1:(1:(1:(9:7|8|9|118|73|74|122|47|(11:49|50|113|51|52|53|54|120|55|(10:58|109|59|(1:61)|62|67|68|111|69|(7:72|118|73|74|122|47|(4:99|101|102|103)(0)))|71)(0))(2:14|15))(14:16|116|17|18|109|59|(0)|62|67|68|111|69|(0)|71))(1:23))(2:24|(2:26|27)(2:28|(2:30|31)(3:32|(1:35)|71)))|36|(3:38|(3:40|(2:42|125)(1:126)|43)|124)(1:44)|45|46|122|47|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02de, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02df, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02e1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02e2, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0171 A[Catch: all -> 0x02de, Exception -> 0x02e1, TRY_LEAVE, TryCatch #10 {Exception -> 0x02e1, all -> 0x02de, blocks: (B:47:0x016b, B:49:0x0171, B:53:0x01ac), top: B:122:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ea  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0294 -> B:118:0x02a0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Mutex mutex;
        String str;
        Mutex mutex2;
        int i;
        List listEmptyList;
        int i2;
        Iterator it;
        List list;
        Mutex mutex3;
        int i3;
        int i4;
        Object obj3;
        UserDeviceInfo userDeviceInfo;
        Object obj4;
        List list2;
        Object obj5;
        int i5;
        int i6;
        Object obj6;
        File file;
        Mutex mutex4;
        UserDeviceInfo userDeviceInfo2;
        Iterator it2;
        int i7;
        long j;
        Object objC;
        Mutex mutex5;
        String deviceOsVersion;
        int i8;
        Object objF;
        Object next;
        File file2;
        long length;
        UploadEapLogNetSource$uploadEapLog$2 uploadEapLogNetSource$uploadEapLog$2 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = uploadEapLogNetSource$uploadEapLog$2.label;
        try {
        } catch (Exception e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        if (i9 == 0) {
            ResultKt.throwOnFailure(obj);
            gp4.d("DLF.DUMP", "<top>.uploadEapLog(), lock check:" + UploadEapLogNetSource.mutex.isLocked());
            if (b.j()) {
                gp4.d("DLF.DUMP", "uploadEapLog(), isNoCloudRegion no upload");
                return Unit.INSTANCE;
            }
            if (TextUtils.isEmpty(UploadEapLogNetSource.com.heytap.databaseengineservice.db.table.DBTableConstants.UserBoundDeviceTable.guid java.lang.String)) {
                gp4.d("DLF.DUMP", "uploadEapLog(), guid is empty no upload");
                return Unit.INSTANCE;
            }
            Mutex mutex6 = UploadEapLogNetSource.mutex;
            str = uploadEapLogNetSource$uploadEapLog$2.$dir;
            uploadEapLogNetSource$uploadEapLog$2.L$0 = mutex6;
            uploadEapLogNetSource$uploadEapLog$2.L$1 = str;
            uploadEapLogNetSource$uploadEapLog$2.I$0 = 0;
            uploadEapLogNetSource$uploadEapLog$2.label = 1;
            if (mutex6.lock(null, uploadEapLogNetSource$uploadEapLog$2) != coroutine_suspended) {
                mutex2 = mutex6;
                i = 0;
            }
            return coroutine_suspended;
        }
        if (i9 == 1) {
            i = uploadEapLogNetSource$uploadEapLog$2.I$0;
            str = (String) uploadEapLogNetSource$uploadEapLog$2.L$1;
            Mutex mutex7 = (Mutex) uploadEapLogNetSource$uploadEapLog$2.L$0;
            ResultKt.throwOnFailure(obj);
            mutex2 = mutex7;
        } else {
            if (i9 == 2) {
                long j2 = uploadEapLogNetSource$uploadEapLog$2.J$0;
                int i10 = uploadEapLogNetSource$uploadEapLog$2.I$3;
                i7 = uploadEapLogNetSource$uploadEapLog$2.I$2;
                int i11 = uploadEapLogNetSource$uploadEapLog$2.I$1;
                int i12 = uploadEapLogNetSource$uploadEapLog$2.I$0;
                List list3 = (List) uploadEapLogNetSource$uploadEapLog$2.L$6;
                file = (File) uploadEapLogNetSource$uploadEapLog$2.L$5;
                obj6 = uploadEapLogNetSource$uploadEapLog$2.L$4;
                Iterator it3 = (Iterator) uploadEapLogNetSource$uploadEapLog$2.L$3;
                Object obj7 = (Iterable) uploadEapLogNetSource$uploadEapLog$2.L$2;
                userDeviceInfo2 = (UserDeviceInfo) uploadEapLogNetSource$uploadEapLog$2.L$1;
                Mutex mutex8 = (Mutex) uploadEapLogNetSource$uploadEapLog$2.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i5 = i12;
                    mutex4 = mutex8;
                    list2 = list3;
                    obj4 = obj7;
                    obj5 = null;
                    i6 = i11;
                    it2 = it3;
                    i4 = i10;
                    j = j2;
                    objC = obj;
                    String str2 = (String) objC;
                    UploadEapLogNetSource uploadEapLogNetSource = UploadEapLogNetSource.a;
                    String model = userDeviceInfo2.getModel();
                    Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
                    deviceOsVersion = userDeviceInfo2.getDeviceOsVersion();
                    if (deviceOsVersion == null) {
                    }
                    String otaVersion = userDeviceInfo2.getOtaVersion();
                    String str3 = deviceOsVersion;
                    Intrinsics.checkNotNullExpressionValue(otaVersion, "getOtaVersion(...)");
                    Integer numBoxInt = Boxing.boxInt(Build.VERSION.SDK_INT);
                    String str4 = UploadEapLogNetSource.com.heytap.databaseengineservice.db.table.DBTableConstants.UserBoundDeviceTable.guid java.lang.String;
                    Long lBoxLong = Boxing.boxLong(j);
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    File file3 = file;
                    String firmwareVersion = userDeviceInfo2.getFirmwareVersion();
                    Intrinsics.checkNotNullExpressionValue(firmwareVersion, "getFirmwareVersion(...)");
                    uploadEapLogNetSource$uploadEapLog$2.L$0 = mutex4;
                    uploadEapLogNetSource$uploadEapLog$2.L$1 = userDeviceInfo2;
                    uploadEapLogNetSource$uploadEapLog$2.L$2 = SpillingKt.nullOutSpilledVariable(obj4);
                    uploadEapLogNetSource$uploadEapLog$2.L$3 = it2;
                    uploadEapLogNetSource$uploadEapLog$2.L$4 = SpillingKt.nullOutSpilledVariable(obj6);
                    uploadEapLogNetSource$uploadEapLog$2.L$5 = SpillingKt.nullOutSpilledVariable(file3);
                    uploadEapLogNetSource$uploadEapLog$2.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                    uploadEapLogNetSource$uploadEapLog$2.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                    uploadEapLogNetSource$uploadEapLog$2.I$0 = i5;
                    uploadEapLogNetSource$uploadEapLog$2.I$1 = i6;
                    uploadEapLogNetSource$uploadEapLog$2.I$2 = i7;
                    uploadEapLogNetSource$uploadEapLog$2.I$3 = i4;
                    uploadEapLogNetSource$uploadEapLog$2.J$0 = j;
                    uploadEapLogNetSource$uploadEapLog$2.label = 3;
                    Object obj8 = obj5;
                    i8 = i4;
                    obj2 = obj8;
                    Iterator it4 = it2;
                    UserDeviceInfo userDeviceInfo3 = userDeviceInfo2;
                    mutex5 = mutex4;
                    objF = uploadEapLogNetSource.f(str2, model, str3, otaVersion, numBoxInt, str4, lBoxLong, name, firmwareVersion, uploadEapLogNetSource$uploadEapLog$2);
                    if (objF != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                } catch (Exception e2) {
                    e = e2;
                    mutex = mutex8;
                    obj2 = null;
                    gp4.d("DLF.DUMP", "<top>.uploadEapLog() error:" + e.getMessage());
                    Unit unit = Unit.INSTANCE;
                    mutex.unlock(obj2);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex = mutex8;
                    obj2 = null;
                    mutex.unlock(obj2);
                    throw th;
                }
            }
            if (i9 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = uploadEapLogNetSource$uploadEapLog$2.I$3;
            int i14 = uploadEapLogNetSource$uploadEapLog$2.I$1;
            int i15 = uploadEapLogNetSource$uploadEapLog$2.I$0;
            List list4 = (List) uploadEapLogNetSource$uploadEapLog$2.L$7;
            Iterator it5 = (Iterator) uploadEapLogNetSource$uploadEapLog$2.L$3;
            Object obj9 = (Iterable) uploadEapLogNetSource$uploadEapLog$2.L$2;
            UserDeviceInfo userDeviceInfo4 = (UserDeviceInfo) uploadEapLogNetSource$uploadEapLog$2.L$1;
            Mutex mutex9 = (Mutex) uploadEapLogNetSource$uploadEapLog$2.L$0;
            ResultKt.throwOnFailure(obj);
            i8 = i13;
            i3 = i14;
            obj3 = obj9;
            mutex3 = mutex9;
            obj2 = null;
            objF = obj;
            i2 = i15;
            list = list4;
            userDeviceInfo = userDeviceInfo4;
            it = it5;
            try {
                gp4.d("DLF.DUMP", "<top>.uploadEapLog()  " + ((NetResult) objF));
                uploadEapLogNetSource$uploadEapLog$2 = this;
                i4 = i8;
            } catch (Exception e3) {
                e = e3;
                mutex = mutex3;
                try {
                    gp4.d("DLF.DUMP", "<top>.uploadEapLog() error:" + e.getMessage());
                    Unit unit2 = Unit.INSTANCE;
                    mutex.unlock(obj2);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    mutex.unlock(obj2);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                mutex = mutex3;
                mutex.unlock(obj2);
                throw th;
            }
            if (it.hasNext()) {
                try {
                    try {
                        next = it.next();
                        file2 = (File) next;
                        length = file2.length();
                        ded dedVar = ded.a;
                        String absolutePath = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        uploadEapLogNetSource$uploadEapLog$2.L$0 = mutex3;
                        uploadEapLogNetSource$uploadEapLog$2.L$1 = userDeviceInfo;
                        uploadEapLogNetSource$uploadEapLog$2.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                        uploadEapLogNetSource$uploadEapLog$2.L$3 = it;
                        uploadEapLogNetSource$uploadEapLog$2.L$4 = SpillingKt.nullOutSpilledVariable(next);
                        uploadEapLogNetSource$uploadEapLog$2.L$5 = file2;
                        uploadEapLogNetSource$uploadEapLog$2.L$6 = SpillingKt.nullOutSpilledVariable(list);
                        uploadEapLogNetSource$uploadEapLog$2.L$7 = null;
                        uploadEapLogNetSource$uploadEapLog$2.I$0 = i2;
                        uploadEapLogNetSource$uploadEapLog$2.I$1 = i3;
                        uploadEapLogNetSource$uploadEapLog$2.I$2 = 0;
                        uploadEapLogNetSource$uploadEapLog$2.I$3 = i4;
                        uploadEapLogNetSource$uploadEapLog$2.J$0 = length;
                        uploadEapLogNetSource$uploadEapLog$2.label = 2;
                        objC = ded.c(dedVar, absolutePath, null, uploadEapLogNetSource$uploadEapLog$2, 2, null);
                    } catch (Exception e4) {
                        e = e4;
                        obj2 = null;
                    } catch (Throwable th5) {
                        th = th5;
                        obj2 = null;
                    }
                } catch (Exception e5) {
                    e = e5;
                    obj2 = null;
                    mutex = mutex3;
                    gp4.d("DLF.DUMP", "<top>.uploadEapLog() error:" + e.getMessage());
                    Unit unit22 = Unit.INSTANCE;
                    mutex.unlock(obj2);
                    return Unit.INSTANCE;
                } catch (Throwable th6) {
                    th = th6;
                    obj2 = null;
                    mutex = mutex3;
                    mutex.unlock(obj2);
                    throw th;
                }
                obj5 = null;
                if (objC != coroutine_suspended) {
                    try {
                        obj4 = obj3;
                        userDeviceInfo2 = userDeviceInfo;
                        file = file2;
                        Mutex mutex10 = mutex3;
                        i5 = i2;
                        mutex4 = mutex10;
                        List list5 = list;
                        i6 = i3;
                        obj6 = next;
                        list2 = list5;
                        it2 = it;
                        i7 = 0;
                        j = length;
                        try {
                            String str22 = (String) objC;
                            UploadEapLogNetSource uploadEapLogNetSource2 = UploadEapLogNetSource.a;
                            String model2 = userDeviceInfo2.getModel();
                            Intrinsics.checkNotNullExpressionValue(model2, "getModel(...)");
                            deviceOsVersion = userDeviceInfo2.getDeviceOsVersion();
                            if (deviceOsVersion == null) {
                                deviceOsVersion = "V7.2";
                            }
                            String otaVersion2 = userDeviceInfo2.getOtaVersion();
                            String str32 = deviceOsVersion;
                            Intrinsics.checkNotNullExpressionValue(otaVersion2, "getOtaVersion(...)");
                            Integer numBoxInt2 = Boxing.boxInt(Build.VERSION.SDK_INT);
                            String str42 = UploadEapLogNetSource.com.heytap.databaseengineservice.db.table.DBTableConstants.UserBoundDeviceTable.guid java.lang.String;
                            Long lBoxLong2 = Boxing.boxLong(j);
                            String name2 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            File file32 = file;
                            String firmwareVersion2 = userDeviceInfo2.getFirmwareVersion();
                            Intrinsics.checkNotNullExpressionValue(firmwareVersion2, "getFirmwareVersion(...)");
                            uploadEapLogNetSource$uploadEapLog$2.L$0 = mutex4;
                            uploadEapLogNetSource$uploadEapLog$2.L$1 = userDeviceInfo2;
                            uploadEapLogNetSource$uploadEapLog$2.L$2 = SpillingKt.nullOutSpilledVariable(obj4);
                            uploadEapLogNetSource$uploadEapLog$2.L$3 = it2;
                            uploadEapLogNetSource$uploadEapLog$2.L$4 = SpillingKt.nullOutSpilledVariable(obj6);
                            uploadEapLogNetSource$uploadEapLog$2.L$5 = SpillingKt.nullOutSpilledVariable(file32);
                            uploadEapLogNetSource$uploadEapLog$2.L$6 = SpillingKt.nullOutSpilledVariable(str22);
                            uploadEapLogNetSource$uploadEapLog$2.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                            uploadEapLogNetSource$uploadEapLog$2.I$0 = i5;
                            uploadEapLogNetSource$uploadEapLog$2.I$1 = i6;
                            uploadEapLogNetSource$uploadEapLog$2.I$2 = i7;
                            uploadEapLogNetSource$uploadEapLog$2.I$3 = i4;
                            uploadEapLogNetSource$uploadEapLog$2.J$0 = j;
                            uploadEapLogNetSource$uploadEapLog$2.label = 3;
                            objF = uploadEapLogNetSource2.f(str22, model2, str32, otaVersion2, numBoxInt2, str42, lBoxLong2, name2, firmwareVersion2, uploadEapLogNetSource$uploadEapLog$2);
                        } catch (Exception e6) {
                            e = e6;
                            mutex5 = mutex4;
                            obj2 = obj5;
                        } catch (Throwable th7) {
                            th = th7;
                            mutex5 = mutex4;
                            obj2 = obj5;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        mutex = mutex5;
                        gp4.d("DLF.DUMP", "<top>.uploadEapLog() error:" + e.getMessage());
                        Unit unit222 = Unit.INSTANCE;
                        mutex.unlock(obj2);
                        return Unit.INSTANCE;
                    } catch (Throwable th8) {
                        th = th8;
                        mutex = mutex5;
                        mutex.unlock(obj2);
                        throw th;
                    }
                    Object obj82 = obj5;
                    i8 = i4;
                    obj2 = obj82;
                    Iterator it42 = it2;
                    UserDeviceInfo userDeviceInfo32 = userDeviceInfo2;
                    mutex5 = mutex4;
                    if (objF != coroutine_suspended) {
                        i3 = i6;
                        i2 = i5;
                        list = list2;
                        obj3 = obj4;
                        userDeviceInfo = userDeviceInfo32;
                        mutex3 = mutex5;
                        it = it42;
                        gp4.d("DLF.DUMP", "<top>.uploadEapLog()  " + ((NetResult) objF));
                        uploadEapLogNetSource$uploadEapLog$2 = this;
                        i4 = i8;
                        if (it.hasNext()) {
                            obj2 = null;
                            mutex = mutex3;
                            Unit unit2222 = Unit.INSTANCE;
                            mutex.unlock(obj2);
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        Intrinsics.checkNotNull(userDeviceInfoH);
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles != null) {
            listEmptyList = new ArrayList();
            for (File file4 : fileArrListFiles) {
                if (file4.length() > 0) {
                    listEmptyList.add(file4);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        gp4.d("DLF.DUMP", "<top>.uploadEapLog(), log files size:" + listEmptyList.size() + " in dir:" + str);
        List list6 = listEmptyList;
        i2 = i;
        it = list6.iterator();
        list = listEmptyList;
        mutex3 = mutex2;
        i3 = 0;
        i4 = 0;
        obj3 = list6;
        userDeviceInfo = userDeviceInfoH;
        if (it.hasNext()) {
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UploadEapLogNetSource$uploadEapLog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
