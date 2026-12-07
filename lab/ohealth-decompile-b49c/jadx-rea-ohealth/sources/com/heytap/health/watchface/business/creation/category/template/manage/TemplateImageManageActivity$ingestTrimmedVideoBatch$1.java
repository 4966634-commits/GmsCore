package com.heytap.health.watchface.business.creation.category.template.manage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.IngestTrimmedVideoSlotUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimResult;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kum;
import com.oplus.aiunit.vision.lum;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.qnm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageActivity$ingestTrimmedVideoBatch$1", f = "TemplateImageManageActivity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {574, 614, 655}, m = "invokeSuspend", n = {"scopedRoot", "current", "addedItems", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "$this$forEach$iv", "element$iv", "trimResult", "widgetId", "trimmedUri", "$i$f$forEach", "$i$a$-forEach-TemplateImageManageActivity$ingestTrimmedVideoBatch$1$2", "scopedRoot", "current", "addedItems", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "$this$forEach$iv", "element$iv", "trimResult", "widgetId", "newItem", "trimmedUri", "originVideo", "coverSrc", "overQuotaDraft", "$i$f$forEach", "$i$a$-forEach-TemplateImageManageActivity$ingestTrimmedVideoBatch$1$2", "overQuota", "existingVideoSlotCount", "scopedRoot", "current", "addedItems", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
@SourceDebugExtension({"SMAP\nTemplateImageManageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageManageActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageActivity$ingestTrimmedVideoBatch$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1188:1\n1869#2:1189\n1788#2,4:1190\n1870#2:1195\n774#2:1196\n865#2,2:1197\n1#3:1194\n*S KotlinDebug\n*F\n+ 1 TemplateImageManageActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageActivity$ingestTrimmedVideoBatch$1\n*L\n568#1:1189\n591#1:1190,4\n568#1:1195\n656#1:1196\n656#1:1197,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateImageManageActivity$ingestTrimmedVideoBatch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TemplateVideoTrimResult> $resultItems;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ TemplateImageManageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateImageManageActivity$ingestTrimmedVideoBatch$1(TemplateImageManageActivity templateImageManageActivity, List<TemplateVideoTrimResult> list, Continuation<? super TemplateImageManageActivity$ingestTrimmedVideoBatch$1> continuation) {
        super(2, continuation);
        this.this$0 = templateImageManageActivity;
        this.$resultItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateImageManageActivity$ingestTrimmedVideoBatch$1(this.this$0, this.$resultItems, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0153 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:8:0x002f, B:15:0x007e, B:79:0x03c7, B:81:0x03cb, B:35:0x014d, B:37:0x0153, B:40:0x0178, B:44:0x022c, B:46:0x0232, B:47:0x0242, B:49:0x024d, B:65:0x0282, B:67:0x02bf, B:69:0x02c5, B:72:0x02cd, B:75:0x02db, B:93:0x0528, B:96:0x055e, B:52:0x0258, B:53:0x025d, B:55:0x0263, B:57:0x026f, B:59:0x0275, B:98:0x0578, B:100:0x0588, B:102:0x0590, B:103:0x0594, B:104:0x05af, B:106:0x05b5, B:108:0x05c2, B:109:0x05c6, B:83:0x03fb, B:85:0x04b8, B:90:0x04c2, B:91:0x04cd, B:18:0x00c3, B:21:0x00de, B:23:0x00e6, B:26:0x00ef, B:28:0x00f7, B:29:0x00fb, B:31:0x0126, B:33:0x012c, B:34:0x013a), top: B:133:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0232 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:8:0x002f, B:15:0x007e, B:79:0x03c7, B:81:0x03cb, B:35:0x014d, B:37:0x0153, B:40:0x0178, B:44:0x022c, B:46:0x0232, B:47:0x0242, B:49:0x024d, B:65:0x0282, B:67:0x02bf, B:69:0x02c5, B:72:0x02cd, B:75:0x02db, B:93:0x0528, B:96:0x055e, B:52:0x0258, B:53:0x025d, B:55:0x0263, B:57:0x026f, B:59:0x0275, B:98:0x0578, B:100:0x0588, B:102:0x0590, B:103:0x0594, B:104:0x05af, B:106:0x05b5, B:108:0x05c2, B:109:0x05c6, B:83:0x03fb, B:85:0x04b8, B:90:0x04c2, B:91:0x04cd, B:18:0x00c3, B:21:0x00de, B:23:0x00e6, B:26:0x00ef, B:28:0x00f7, B:29:0x00fb, B:31:0x0126, B:33:0x012c, B:34:0x013a), top: B:133:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0242 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:8:0x002f, B:15:0x007e, B:79:0x03c7, B:81:0x03cb, B:35:0x014d, B:37:0x0153, B:40:0x0178, B:44:0x022c, B:46:0x0232, B:47:0x0242, B:49:0x024d, B:65:0x0282, B:67:0x02bf, B:69:0x02c5, B:72:0x02cd, B:75:0x02db, B:93:0x0528, B:96:0x055e, B:52:0x0258, B:53:0x025d, B:55:0x0263, B:57:0x026f, B:59:0x0275, B:98:0x0578, B:100:0x0588, B:102:0x0590, B:103:0x0594, B:104:0x05af, B:106:0x05b5, B:108:0x05c2, B:109:0x05c6, B:83:0x03fb, B:85:0x04b8, B:90:0x04c2, B:91:0x04cd, B:18:0x00c3, B:21:0x00de, B:23:0x00e6, B:26:0x00ef, B:28:0x00f7, B:29:0x00fb, B:31:0x0126, B:33:0x012c, B:34:0x013a), top: B:133:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03cb A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:8:0x002f, B:15:0x007e, B:79:0x03c7, B:81:0x03cb, B:35:0x014d, B:37:0x0153, B:40:0x0178, B:44:0x022c, B:46:0x0232, B:47:0x0242, B:49:0x024d, B:65:0x0282, B:67:0x02bf, B:69:0x02c5, B:72:0x02cd, B:75:0x02db, B:93:0x0528, B:96:0x055e, B:52:0x0258, B:53:0x025d, B:55:0x0263, B:57:0x026f, B:59:0x0275, B:98:0x0578, B:100:0x0588, B:102:0x0590, B:103:0x0594, B:104:0x05af, B:106:0x05b5, B:108:0x05c2, B:109:0x05c6, B:83:0x03fb, B:85:0x04b8, B:90:0x04c2, B:91:0x04cd, B:18:0x00c3, B:21:0x00de, B:23:0x00e6, B:26:0x00ef, B:28:0x00f7, B:29:0x00fb, B:31:0x0126, B:33:0x012c, B:34:0x013a), top: B:133:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03fb A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:8:0x002f, B:15:0x007e, B:79:0x03c7, B:81:0x03cb, B:35:0x014d, B:37:0x0153, B:40:0x0178, B:44:0x022c, B:46:0x0232, B:47:0x0242, B:49:0x024d, B:65:0x0282, B:67:0x02bf, B:69:0x02c5, B:72:0x02cd, B:75:0x02db, B:93:0x0528, B:96:0x055e, B:52:0x0258, B:53:0x025d, B:55:0x0263, B:57:0x026f, B:59:0x0275, B:98:0x0578, B:100:0x0588, B:102:0x0590, B:103:0x0594, B:104:0x05af, B:106:0x05b5, B:108:0x05c2, B:109:0x05c6, B:83:0x03fb, B:85:0x04b8, B:90:0x04c2, B:91:0x04cd, B:18:0x00c3, B:21:0x00de, B:23:0x00e6, B:26:0x00ef, B:28:0x00f7, B:29:0x00fb, B:31:0x0126, B:33:0x012c, B:34:0x013a), top: B:133:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0578 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:8:0x002f, B:15:0x007e, B:79:0x03c7, B:81:0x03cb, B:35:0x014d, B:37:0x0153, B:40:0x0178, B:44:0x022c, B:46:0x0232, B:47:0x0242, B:49:0x024d, B:65:0x0282, B:67:0x02bf, B:69:0x02c5, B:72:0x02cd, B:75:0x02db, B:93:0x0528, B:96:0x055e, B:52:0x0258, B:53:0x025d, B:55:0x0263, B:57:0x026f, B:59:0x0275, B:98:0x0578, B:100:0x0588, B:102:0x0590, B:103:0x0594, B:104:0x05af, B:106:0x05b5, B:108:0x05c2, B:109:0x05c6, B:83:0x03fb, B:85:0x04b8, B:90:0x04c2, B:91:0x04cd, B:18:0x00c3, B:21:0x00de, B:23:0x00e6, B:26:0x00ef, B:28:0x00f7, B:29:0x00fb, B:31:0x0126, B:33:0x012c, B:34:0x013a), top: B:133:0x0013 }] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0174 -> B:97:0x0574). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x03c2 -> B:79:0x03c7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x055e -> B:82:0x03f2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        RecyclerView recyclerView;
        String strH;
        List<TemplateImageItem> list;
        ArrayList arrayList;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        Object obj2;
        TemplateImageManageActivity templateImageManageActivity;
        Iterator it;
        int i;
        Proto.DeviceInfo deviceInfoS;
        TemplateImageItem templateImageItemCopy$default;
        Ref.IntRef intRef3;
        Object obj3;
        TemplateImageManageActivity templateImageManageActivity2;
        Iterator it2;
        ArrayList arrayList2;
        String str;
        int i2;
        List<TemplateImageItem> list2;
        TemplateVideoTrimResult templateVideoTrimResult;
        Object next;
        String str2;
        Object obj4;
        String str3;
        int i3;
        String str4;
        int i4;
        int i5;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        ?? r1 = 3;
        String str5 = "access$getTAG$p$s-4995371(...)";
        try {
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    strH = kum.a.h();
                    if (strH == null || StringsKt.isBlank(strH)) {
                        iin.e(this.this$0.getString(R$string.watch_face_video_save_fail));
                        Unit unit = Unit.INSTANCE;
                        this.this$0.isMediaEditorActive = false;
                        RecyclerView recyclerView4 = this.this$0.recyclerView;
                        if (recyclerView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView4 = null;
                        }
                        final TemplateImageManageActivity templateImageManageActivity3 = this.this$0;
                        recyclerView4.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                TemplateImageManageActivity.Va(templateImageManageActivity3);
                            }
                        });
                        return unit;
                    }
                    TemplateImageManageAdapter templateImageManageAdapter = this.this$0.adapter;
                    if (templateImageManageAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        templateImageManageAdapter = null;
                    }
                    List<TemplateImageItem> mutableList = CollectionsKt.toMutableList((Collection) templateImageManageAdapter.D());
                    ArrayList arrayList3 = new ArrayList();
                    Ref.IntRef intRef4 = new Ref.IntRef();
                    intRef4.element = TemplateImageItem.DEFAULT_WIDTH;
                    Ref.IntRef intRef5 = new Ref.IntRef();
                    intRef5.element = TemplateImageItem.DEFAULT_HEIGHT;
                    lum lumVar = (lum) this.this$0.k;
                    if (lumVar != null && (deviceInfoS = lumVar.s()) != null) {
                        intRef4.element = deviceInfoS.getScreenWidth();
                        intRef5.element = deviceInfoS.getScreenHeight();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    List<TemplateVideoTrimResult> list3 = this.$resultItems;
                    list = mutableList;
                    arrayList = arrayList3;
                    intRef = intRef4;
                    intRef2 = intRef5;
                    obj2 = list3;
                    templateImageManageActivity = this.this$0;
                    it = list3.iterator();
                    i = 0;
                    if (it.hasNext()) {
                    }
                } else if (i6 == 1) {
                    int i7 = this.I$1;
                    i4 = this.I$0;
                    String str6 = (String) this.L$11;
                    String str7 = (String) this.L$10;
                    TemplateVideoTrimResult templateVideoTrimResult2 = (TemplateVideoTrimResult) this.L$9;
                    Object obj5 = this.L$8;
                    it2 = (Iterator) this.L$7;
                    templateImageManageActivity2 = (TemplateImageManageActivity) this.L$6;
                    obj4 = (Iterable) this.L$5;
                    intRef3 = (Ref.IntRef) this.L$4;
                    Ref.IntRef intRef6 = (Ref.IntRef) this.L$3;
                    arrayList2 = (ArrayList) this.L$2;
                    List<TemplateImageItem> list4 = (List) this.L$1;
                    String str8 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str8;
                    list2 = list4;
                    next = obj5;
                    str3 = str7;
                    str4 = str6;
                    intRef = intRef6;
                    str2 = "access$getTAG$p$s-4995371(...)";
                    templateVideoTrimResult = templateVideoTrimResult2;
                    i3 = i7;
                    templateImageItemCopy$default = (TemplateImageItem) obj;
                    if (templateImageItemCopy$default != null) {
                    }
                    str5 = str;
                    coroutine_suspended = obj3;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        recyclerView2 = null;
                        this.this$0.isMediaEditorActive = false;
                        recyclerView3 = this.this$0.recyclerView;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView3 = recyclerView2;
                        }
                        final TemplateImageManageActivity templateImageManageActivity4 = this.this$0;
                        recyclerView3.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                TemplateImageManageActivity.Va(templateImageManageActivity4);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    int i8 = this.I$0;
                    TemplateImageItem templateImageItem = (TemplateImageItem) this.L$13;
                    str3 = (String) this.L$10;
                    it2 = (Iterator) this.L$7;
                    templateImageManageActivity2 = (TemplateImageManageActivity) this.L$6;
                    Object obj6 = (Iterable) this.L$5;
                    intRef3 = (Ref.IntRef) this.L$4;
                    Ref.IntRef intRef7 = (Ref.IntRef) this.L$3;
                    ArrayList arrayList4 = (ArrayList) this.L$2;
                    list = (List) this.L$1;
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayList2 = arrayList4;
                    String str9 = "access$getTAG$p$s-4995371(...)";
                    Object obj7 = obj6;
                    obj3 = coroutine_suspended;
                    intRef = intRef7;
                    Object objNb = obj;
                    SLRsp sLRsp = (SLRsp) objNb;
                    if (sLRsp != null) {
                        String str10 = templateImageManageActivity2.l;
                        String str11 = str9;
                        Intrinsics.checkNotNullExpressionValue(str10, str11);
                        hnp.g(str10, "overQuota smartLayout fail widgetId=" + str3);
                        iin.e(templateImageManageActivity2.getString(R$string.watch_face_video_save_fail));
                        i = i8;
                        strH = str;
                        arrayList = arrayList2;
                        it = it2;
                        templateImageManageActivity = templateImageManageActivity2;
                        intRef2 = intRef3;
                        obj2 = obj7;
                        str5 = str11;
                        coroutine_suspended = obj3;
                        if (it.hasNext()) {
                            next = it.next();
                            templateVideoTrimResult = (TemplateVideoTrimResult) next;
                            String widgetId = templateVideoTrimResult.getWidgetId();
                            String string = templateVideoTrimResult.getVideoUri().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            if (IngestTrimmedVideoSlotUseCase.INSTANCE.b(list, string)) {
                                obj3 = coroutine_suspended;
                                str11 = str5;
                                str5 = str11;
                                coroutine_suspended = obj3;
                                if (it.hasNext()) {
                                    String str12 = strH;
                                    ArrayList arrayList5 = arrayList;
                                    Ref.IntRef intRef8 = intRef;
                                    Ref.IntRef intRef9 = intRef2;
                                    List<TemplateImageItem> list5 = list;
                                    Object obj8 = coroutine_suspended;
                                    if (arrayList5.isEmpty()) {
                                        recyclerView2 = null;
                                    } else {
                                        TemplateImageManageAdapter templateImageManageAdapter2 = this.this$0.adapter;
                                        if (templateImageManageAdapter2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                            templateImageManageAdapter2 = null;
                                        }
                                        templateImageManageAdapter2.U(list5);
                                        kum.a.o(list5);
                                        this.this$0.modified = true;
                                        TemplateImageManageActivity templateImageManageActivity5 = this.this$0;
                                        ArrayList arrayList6 = new ArrayList();
                                        for (Object obj9 : arrayList5) {
                                            if (((TemplateImageItem) obj9).isVideoSlot()) {
                                                arrayList6.add(obj9);
                                            }
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(str12);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(list5);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList5);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(intRef8);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(intRef9);
                                        recyclerView2 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.L$12 = null;
                                        this.L$13 = null;
                                        this.L$14 = null;
                                        this.L$15 = null;
                                        this.label = 3;
                                        if (templateImageManageActivity5.ib(arrayList6, str12, this) == obj8) {
                                            return obj8;
                                        }
                                    }
                                    this.this$0.isMediaEditorActive = false;
                                    recyclerView3 = this.this$0.recyclerView;
                                    if (recyclerView3 == null) {
                                    }
                                    final TemplateImageManageActivity templateImageManageActivity42 = this.this$0;
                                    recyclerView3.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            TemplateImageManageActivity.Va(templateImageManageActivity42);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                }
                            } else {
                                Context applicationContext = templateImageManageActivity.getApplicationContext();
                                String str13 = str5;
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                IngestTrimmedVideoSlotUseCase ingestTrimmedVideoSlotUseCase = new IngestTrimmedVideoSlotUseCase(applicationContext);
                                String string2 = templateVideoTrimResult.getCoverUri().toString();
                                TemplateSlotMediaType mediaType = templateVideoTrimResult.getMediaType();
                                kum kumVar = kum.a;
                                qnm qnmVarK = kumVar.k();
                                TemplateFrameItem templateFrameItemD = kumVar.d();
                                int i9 = intRef.element;
                                int i10 = intRef2.element;
                                boolean zJ = kumVar.j();
                                boolean zI = kumVar.i();
                                this.L$0 = strH;
                                this.L$1 = list;
                                this.L$2 = arrayList;
                                this.L$3 = intRef;
                                this.L$4 = intRef2;
                                String str14 = strH;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(obj2);
                                this.L$6 = templateImageManageActivity;
                                this.L$7 = it;
                                this.L$8 = SpillingKt.nullOutSpilledVariable(next);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult);
                                this.L$10 = widgetId;
                                this.L$11 = SpillingKt.nullOutSpilledVariable(string);
                                ArrayList arrayList7 = arrayList;
                                this.L$12 = null;
                                this.L$13 = null;
                                this.L$14 = null;
                                this.L$15 = null;
                                this.I$0 = i;
                                this.I$1 = 0;
                                this.label = 1;
                                Ref.IntRef intRef10 = intRef;
                                TemplateImageManageActivity templateImageManageActivity6 = templateImageManageActivity;
                                Ref.IntRef intRef11 = intRef2;
                                Iterator it3 = it;
                                List<TemplateImageItem> list6 = list;
                                str2 = str13;
                                int i11 = i;
                                Object objC = ingestTrimmedVideoSlotUseCase.c(widgetId, string, str14, qnmVarK, templateFrameItemD, i9, i10, zJ, zI, string2, mediaType, this);
                                if (objC == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = objC;
                                str3 = widgetId;
                                str = str14;
                                it2 = it3;
                                obj4 = obj2;
                                arrayList2 = arrayList7;
                                templateImageManageActivity2 = templateImageManageActivity6;
                                intRef3 = intRef11;
                                i4 = i11;
                                list2 = list6;
                                i3 = 0;
                                str4 = string;
                                intRef = intRef10;
                                templateImageItemCopy$default = (TemplateImageItem) obj;
                                if (templateImageItemCopy$default != null) {
                                    iin.e(templateImageManageActivity2.getString(R$string.watch_face_video_save_fail));
                                    Object obj10 = obj4;
                                    obj3 = coroutine_suspended;
                                    str11 = str2;
                                    int i12 = i4;
                                    arrayList = arrayList2;
                                    it = it2;
                                    templateImageManageActivity = templateImageManageActivity2;
                                    i = i12;
                                    obj2 = obj10;
                                    list = list2;
                                    strH = str;
                                    intRef2 = intRef3;
                                } else {
                                    String str15 = str4;
                                    List<TemplateImageItem> list7 = list2;
                                    obj7 = obj4;
                                    if ((list7 instanceof Collection) && list7.isEmpty()) {
                                        i5 = 0;
                                    } else {
                                        Iterator it4 = list7.iterator();
                                        i5 = 0;
                                        while (it4.hasNext()) {
                                            if (((TemplateImageItem) it4.next()).isVideoSlot() && (i5 = i5 + 1) < 0) {
                                                CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                    ?? r3 = i5 >= 6 ? 1 : 0;
                                    Object obj11 = coroutine_suspended;
                                    String str16 = templateImageManageActivity2.l;
                                    Intrinsics.checkNotNullExpressionValue(str16, str2);
                                    str9 = str2;
                                    TemplateSlotMediaType mediaType2 = templateImageItemCopy$default.getMediaType();
                                    int i13 = i3;
                                    ?? sb = new StringBuilder();
                                    int i14 = i4;
                                    sb.append("ingestTrimmedVideoBatch gate widgetId=");
                                    sb.append(str3);
                                    sb.append(" existingVideoSlotCount=");
                                    sb.append(i5);
                                    sb.append(" max=6 overQuota=");
                                    sb.append(r3);
                                    sb.append(" mediaType=");
                                    sb.append(mediaType2);
                                    hnp.d(str16, sb.toString());
                                    if (r3 == 0) {
                                        obj3 = obj11;
                                        str11 = str9;
                                        i2 = i14;
                                        TemplateImageItem templateImageItem2 = templateImageItemCopy$default;
                                        arrayList2.add(templateImageItem2);
                                        list2.add(0, templateImageItem2);
                                        templateImageManageActivity2.batchImportIndex++;
                                        list = list2;
                                        i = i2;
                                        strH = str;
                                        arrayList = arrayList2;
                                        it = it2;
                                        templateImageManageActivity = templateImageManageActivity2;
                                        intRef2 = intRef3;
                                        obj2 = obj7;
                                    } else {
                                        String cover = templateImageItemCopy$default.getCover();
                                        if (cover == null) {
                                            cover = templateImageItemCopy$default.getSourceUri();
                                        }
                                        String str17 = cover;
                                        if (str17 == null || StringsKt.isBlank(str17)) {
                                            obj3 = obj11;
                                            str11 = str9;
                                            String str18 = templateImageManageActivity2.l;
                                            Intrinsics.checkNotNullExpressionValue(str18, str11);
                                            hnp.g(str18, "overQuota skip: blank cover widgetId=" + str3);
                                            iin.e(templateImageManageActivity2.getString(R$string.watch_face_video_save_fail));
                                            arrayList = arrayList2;
                                            it = it2;
                                            templateImageManageActivity = templateImageManageActivity2;
                                            i = i14;
                                            obj2 = obj7;
                                            list = list2;
                                            strH = str;
                                            intRef2 = intRef3;
                                        } else {
                                            TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, str17, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, TemplateSlotMediaType.IMAGE, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -20971521, -65537, 3, null);
                                            templateImageItem = templateImageItemCopy$default;
                                            this.L$0 = str;
                                            this.L$1 = list2;
                                            this.L$2 = arrayList2;
                                            this.L$3 = intRef;
                                            this.L$4 = intRef3;
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(obj7);
                                            this.L$6 = templateImageManageActivity2;
                                            this.L$7 = it2;
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(next);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult);
                                            this.L$10 = str3;
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(str15);
                                            this.L$13 = templateImageItem;
                                            this.L$14 = SpillingKt.nullOutSpilledVariable(str17);
                                            this.L$15 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default2);
                                            this.I$0 = i14;
                                            this.I$1 = i13;
                                            this.I$2 = r3;
                                            this.I$3 = i5;
                                            this.label = 2;
                                            objNb = templateImageManageActivity2.Nb(templateImageItemCopy$default2, this);
                                            obj3 = obj11;
                                            if (objNb == obj3) {
                                                return obj3;
                                            }
                                            list = list2;
                                            i8 = i14;
                                            SLRsp sLRsp2 = (SLRsp) objNb;
                                            if (sLRsp2 != null) {
                                                str11 = str9;
                                                int i15 = i8;
                                                TemplateImageItem templateImageItemValidBitmap$default = TemplateImageItem.validBitmap$default(sLRsp2.getImageItem(), null, 1, null);
                                                nsh nshVarD = osh.d(str, str3);
                                                templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemValidBitmap$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, osh.e(nshVarD, templateImageItem.getSourceUri()), templateImageItemValidBitmap$default.getSourceUri(), false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, templateImageItem.getMediaType(), null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -29360129, -65537, 3, null);
                                                osh.a(nshVarD);
                                                templateImageManageActivity2.batchHadOverQuotaVideoFrozen = true;
                                                String matchedTimeStyleId = sLRsp2.getMatchedTimeStyleId();
                                                if (matchedTimeStyleId != null) {
                                                    if (StringsKt.isBlank(matchedTimeStyleId)) {
                                                        matchedTimeStyleId = null;
                                                    }
                                                    if (matchedTimeStyleId != null) {
                                                        kum.a.g().put(str3, matchedTimeStyleId);
                                                        Unit unit3 = Unit.INSTANCE;
                                                    }
                                                }
                                                String str19 = templateImageManageActivity2.l;
                                                Intrinsics.checkNotNullExpressionValue(str19, str11);
                                                Ref.IntRef intRef12 = intRef;
                                                hnp.d(str19, "ingestTrimmedVideoBatch overQuota->static ok widgetId=" + str3 + " sourceUri=" + templateImageItemCopy$default.getSourceUri() + " cover=" + templateImageItemCopy$default.getCover() + " mediaType=" + templateImageItemCopy$default.getMediaType() + " motionEnabled=false styleId=" + sLRsp2.getMatchedTimeStyleId());
                                                arrayList2 = arrayList2;
                                                list2 = list;
                                                i2 = i15;
                                                intRef = intRef12;
                                                str = str;
                                                TemplateImageItem templateImageItem22 = templateImageItemCopy$default;
                                                arrayList2.add(templateImageItem22);
                                                list2.add(0, templateImageItem22);
                                                templateImageManageActivity2.batchImportIndex++;
                                                list = list2;
                                                i = i2;
                                                strH = str;
                                                arrayList = arrayList2;
                                                it = it2;
                                                templateImageManageActivity = templateImageManageActivity2;
                                                intRef2 = intRef3;
                                                obj2 = obj7;
                                            }
                                        }
                                    }
                                }
                                str5 = str11;
                                coroutine_suspended = obj3;
                                if (it.hasNext()) {
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                r1 = 0;
                this.this$0.isMediaEditorActive = false;
                recyclerView = this.this$0.recyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = r1;
                }
                final TemplateImageManageActivity templateImageManageActivity7 = this.this$0;
                recyclerView.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateImageManageActivity.Va(templateImageManageActivity7);
                    }
                });
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            this.this$0.isMediaEditorActive = false;
            recyclerView = this.this$0.recyclerView;
            if (recyclerView == null) {
            }
            final TemplateImageManageActivity templateImageManageActivity72 = this.this$0;
            recyclerView.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.b
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateImageManageActivity.Va(templateImageManageActivity72);
                }
            });
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateImageManageActivity$ingestTrimmedVideoBatch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
