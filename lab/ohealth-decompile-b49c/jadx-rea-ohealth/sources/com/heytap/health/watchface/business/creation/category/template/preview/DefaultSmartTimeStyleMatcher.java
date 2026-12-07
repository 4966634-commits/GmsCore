package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.SaveTemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.SmartLayoutCalculate;
import com.oplus.aiunit.vision.MatchedTimeStyleItem;
import com.oplus.aiunit.vision.SLReq;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.SmartTimeImageUpdate;
import com.oplus.aiunit.vision.SmartTimeStyleMatchRequest;
import com.oplus.aiunit.vision.SmartTimeStyleMatchResult;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.co2;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.geo;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ohj;
import com.oplus.aiunit.vision.oq7;
import com.oplus.aiunit.vision.r1n;
import java.io.File;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\t\u0010\bJh\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J/\u0010$\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleMatcher;", "Lcom/oplus/aiunit/vision/ohj;", "<init>", "()V", "Lcom/oplus/aiunit/vision/mhj;", "request", "Lcom/oplus/aiunit/vision/nhj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/mhj;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "", "index", "", "imageKey", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "workspaceRoot", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "Lcom/oplus/aiunit/vision/ten;", "candidateTimeStyles", "Lcom/oplus/aiunit/vision/co2;", "Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/umh;", "videoChain", "", "Lcom/oplus/aiunit/vision/nab;", "matched", "", "g", "(ILjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/util/List;Lcom/oplus/aiunit/vision/co2;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "reason", "defaultStyleId", "e", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/nab;", "styleId", "d", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/nab;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSmartTimeStyleCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSmartTimeStyleCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleMatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n774#2:376\n865#2,2:377\n1573#2:379\n1604#2,4:380\n1573#2:385\n1604#2,4:386\n1878#2,3:390\n1#3:384\n*S KotlinDebug\n*F\n+ 1 TemplateSmartTimeStyleCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleMatcher\n*L\n43#1:376\n43#1:377,2\n57#1:379\n57#1:380,4\n74#1:385\n74#1:386,4\n100#1:390,3\n*E\n"})
/* loaded from: classes2.dex */
public final class DefaultSmartTimeStyleMatcher implements ohj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleMatcher$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "", "TAG", "Ljava/lang/String;", "VERSION_TAG", "REASON_POSITION_DIRECT", "REASON_FALLBACK", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateSmartTimeStyleCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSmartTimeStyleCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleMatcher$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.DefaultSmartTimeStyleMatcher$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            String cover = item.getCover();
            if (cover == null) {
                return false;
            }
            if (StringsKt.isBlank(cover)) {
                cover = null;
            }
            if (cover == null) {
                return false;
            }
            return new File(cover).isFile();
        }

        public Companion() {
        }
    }

    @Override // com.oplus.aiunit.vision.ohj
    @Nullable
    public Object a(@NotNull SmartTimeStyleMatchRequest smartTimeStyleMatchRequest, @NotNull Continuation<? super SmartTimeStyleMatchResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DefaultSmartTimeStyleMatcher$match$2(this, smartTimeStyleMatchRequest, null), continuation);
    }

    public final MatchedTimeStyleItem d(String imageKey, String styleId) {
        return new MatchedTimeStyleItem(imageKey, styleId, "FALLBACK", null);
    }

    public final MatchedTimeStyleItem e(int index, String imageKey, String reason, String defaultStyleId) {
        hnp.b("SmartTimeStyleMatcher", "match[" + index + "] imageKey=" + imageKey + " " + reason + ", fallback defaultStyleId=" + defaultStyleId);
        return d(imageKey, defaultStyleId);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:70|(1:164)|71|72|160|73|74|75|76|158|77|78|152|79|80|148|81|82|156|83|84|144|85|86|150|87|88|162|89|90|146|91|(9:94|166|95|96|(0)(0)|140|141|58|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x046f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0470, code lost:
    
        r25 = r7;
        r23 = r9;
        r27 = r11;
        r22 = r12;
        r12 = r13;
        r24 = r21;
        r13 = r32;
        r26 = r33;
        r9 = r5;
        r21 = r6;
        r11 = r8;
        r5 = r19;
        r8 = r7;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0488, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x048c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x048d, code lost:
    
        r20 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0490, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0491, code lost:
    
        r20 = r2;
        r19 = r21;
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x049a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x049b, code lost:
    
        r5 = r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x049e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x049f, code lost:
    
        r20 = r2;
        r19 = r21;
        r21 = r5;
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x04a9, code lost:
    
        r5 = r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x04ac, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x04ad, code lost:
    
        r20 = r2;
        r19 = r21;
        r21 = r5;
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x04b7, code lost:
    
        r15 = r41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x04ba, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x04bb, code lost:
    
        r20 = r2;
        r19 = r21;
        r21 = r5;
        r3 = r15;
        r12 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x04da, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x04db, code lost:
    
        r5 = r44;
        r20 = r2;
        r19 = r21;
        r6 = r22;
        r3 = r15;
        r12 = r40;
        r15 = r41;
        r7 = r42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r12v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r43v0, types: [com.heytap.health.watchface.business.creation.category.template.preview.DefaultSmartTimeStyleMatcher] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0435 -> B:166:0x044d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(SmartTimeStyleMatchRequest smartTimeStyleMatchRequest, Continuation<? super SmartTimeStyleMatchResult> continuation) {
        DefaultSmartTimeStyleMatcher$matchInternal$1 defaultSmartTimeStyleMatcher$matchInternal$1;
        int i;
        int i2;
        int i3;
        Object obj;
        Collection collection;
        String str;
        Proto.DeviceInfo deviceInfo;
        co2 co2Var;
        Iterator it;
        int i4;
        int i5;
        SmartTimeStyleMatchRequest smartTimeStyleMatchRequest2;
        DefaultSmartTimeStyleMatcher$matchInternal$1 defaultSmartTimeStyleMatcher$matchInternal$12;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        ArrayList arrayList2;
        co2 co2Var2;
        String str5;
        String str6;
        String str7;
        String str8;
        Proto.DeviceInfo deviceInfo2;
        int i6;
        co2 co2Var3;
        Exception e;
        String str9;
        String str10;
        String str11;
        TemplateImageItem templateImageItem;
        DefaultSmartTimeStyleMatcher$matchInternal$1 defaultSmartTimeStyleMatcher$matchInternal$13;
        SLRsp sLRsp;
        int i7;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str12;
        String str13;
        String str14;
        int i8;
        ArrayList arrayList5;
        String str15;
        Object objA;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i9;
        int i10;
        co2 co2Var4;
        String str16;
        DefaultSmartTimeStyleMatcher defaultSmartTimeStyleMatcher = this;
        if (continuation instanceof DefaultSmartTimeStyleMatcher$matchInternal$1) {
            defaultSmartTimeStyleMatcher$matchInternal$1 = (DefaultSmartTimeStyleMatcher$matchInternal$1) continuation;
            int i11 = defaultSmartTimeStyleMatcher$matchInternal$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                defaultSmartTimeStyleMatcher$matchInternal$1.label = i11 - Integer.MIN_VALUE;
            } else {
                defaultSmartTimeStyleMatcher$matchInternal$1 = new DefaultSmartTimeStyleMatcher$matchInternal$1(defaultSmartTimeStyleMatcher, continuation);
            }
        }
        Object obj2 = defaultSmartTimeStyleMatcher$matchInternal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = defaultSmartTimeStyleMatcher$matchInternal$1.label;
        String str17 = "layout-v6-smart-layout-chain";
        String str18 = "SmartTimeStyleMatcher";
        if (i12 == 0) {
            i = 2;
            i2 = 1;
            i3 = 0;
            ResultKt.throwOnFailure(obj2);
            List<TimeStyleChoice> listA = smartTimeStyleMatchRequest.a();
            ArrayList arrayList8 = new ArrayList();
            for (Object obj3 : listA) {
                if (!((TimeStyleChoice) obj3).getIsSmartComposition()) {
                    arrayList8.add(obj3);
                }
            }
            TimeStyleChoice timeStyleChoice = (TimeStyleChoice) CollectionsKt.firstOrNull((List) arrayList8);
            String id = timeStyleChoice != null ? timeStyleChoice.getId() : null;
            hnp.d("SmartTimeStyleMatcher", "match start templateId=" + smartTimeStyleMatchRequest.getTemplateId() + " images=" + smartTimeStyleMatchRequest.e().size() + " defaultStyleId=" + id + " editableRoot=" + smartTimeStyleMatchRequest.getEditableWorkspaceRoot() + " canvas=" + smartTimeStyleMatchRequest.getCanvasWidth() + "x" + smartTimeStyleMatchRequest.getCanvasHeight());
            if (id == null) {
                hnp.b("SmartTimeStyleMatcher", "match: no timeStyle available, all images unmatched");
                List listEmptyList = CollectionsKt.emptyList();
                List<TemplateImageItem> listE = smartTimeStyleMatchRequest.e();
                ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listE, 10));
                int i13 = 0;
                for (Object obj4 : listE) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList9.add(r1n.a((TemplateImageItem) obj4, i13));
                    i13 = i14;
                }
                return new SmartTimeStyleMatchResult(listEmptyList, arrayList9, null, "layout-v6-smart-layout-chain", 4, null);
            }
            String editableWorkspaceRoot = smartTimeStyleMatchRequest.getEditableWorkspaceRoot();
            if (editableWorkspaceRoot == null || StringsKt.isBlank(editableWorkspaceRoot)) {
                editableWorkspaceRoot = null;
            }
            if (editableWorkspaceRoot == null) {
                hnp.b("SmartTimeStyleMatcher", "match aborted: editableWorkspaceRoot is null or blank, keep existing time styles templateId=" + smartTimeStyleMatchRequest.getTemplateId() + " images=" + smartTimeStyleMatchRequest.e().size());
                List listEmptyList2 = CollectionsKt.emptyList();
                List<TemplateImageItem> listE2 = smartTimeStyleMatchRequest.e();
                ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listE2, 10));
                int i15 = 0;
                for (Object obj5 : listE2) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList10.add(r1n.a((TemplateImageItem) obj5, i15));
                    i15 = i16;
                }
                return new SmartTimeStyleMatchResult(listEmptyList2, arrayList10, CollectionsKt.emptyList(), "layout-v6-smart-layout-chain");
            }
            ArrayList arrayList11 = new ArrayList();
            ArrayList arrayList12 = new ArrayList();
            Proto.DeviceInfo deviceInfoBuild = Proto.DeviceInfo.newBuilder().setScreenWidth(smartTimeStyleMatchRequest.getCanvasWidth()).setScreenHeight(smartTimeStyleMatchRequest.getCanvasHeight()).build();
            String str19 = id;
            co2 co2Var5 = new co2(new SmartLayoutCalculate(), new oq7(), new dh6(), new SaveTemplateImageItem());
            co2 co2Var6 = new co2(new SmartLayoutCalculate(), new oq7(), new geo());
            List<TemplateImageItem> listE3 = smartTimeStyleMatchRequest.e();
            Iterator it2 = listE3.iterator();
            obj = listE3;
            collection = arrayList8;
            str = "match[";
            deviceInfo = deviceInfoBuild;
            co2Var = co2Var5;
            it = it2;
            i4 = 0;
            i5 = 0;
            smartTimeStyleMatchRequest2 = smartTimeStyleMatchRequest;
            defaultSmartTimeStyleMatcher$matchInternal$12 = defaultSmartTimeStyleMatcher$matchInternal$1;
            str2 = "] imageKey=";
            str3 = editableWorkspaceRoot;
            str4 = str19;
            arrayList = arrayList11;
            arrayList2 = arrayList12;
            co2Var2 = co2Var6;
            if (it.hasNext()) {
            }
        } else if (i12 == 1) {
            int i17 = defaultSmartTimeStyleMatcher$matchInternal$1.I$1;
            int i18 = defaultSmartTimeStyleMatcher$matchInternal$1.I$0;
            Iterator it3 = (Iterator) defaultSmartTimeStyleMatcher$matchInternal$1.L$10;
            Object obj6 = (Iterable) defaultSmartTimeStyleMatcher$matchInternal$1.L$9;
            co2 co2Var7 = (co2) defaultSmartTimeStyleMatcher$matchInternal$1.L$8;
            co2 co2Var8 = (co2) defaultSmartTimeStyleMatcher$matchInternal$1.L$7;
            Proto.DeviceInfo deviceInfo3 = (Proto.DeviceInfo) defaultSmartTimeStyleMatcher$matchInternal$1.L$6;
            ?? r12 = (List) defaultSmartTimeStyleMatcher$matchInternal$1.L$5;
            ?? r13 = (List) defaultSmartTimeStyleMatcher$matchInternal$1.L$4;
            String str20 = (String) defaultSmartTimeStyleMatcher$matchInternal$1.L$3;
            String str21 = (String) defaultSmartTimeStyleMatcher$matchInternal$1.L$2;
            Collection collection2 = (List) defaultSmartTimeStyleMatcher$matchInternal$1.L$1;
            SmartTimeStyleMatchRequest smartTimeStyleMatchRequest3 = (SmartTimeStyleMatchRequest) defaultSmartTimeStyleMatcher$matchInternal$1.L$0;
            ResultKt.throwOnFailure(obj2);
            str8 = "layout-v6-smart-layout-chain";
            collection = collection2;
            str3 = str20;
            i5 = i18;
            obj = obj6;
            co2Var2 = co2Var7;
            co2Var = co2Var8;
            arrayList = r13;
            str10 = "] imageKey=";
            str9 = "match[";
            str11 = "SmartTimeStyleMatcher";
            arrayList3 = r12;
            defaultSmartTimeStyleMatcher$matchInternal$12 = defaultSmartTimeStyleMatcher$matchInternal$1;
            it = it3;
            i4 = i17;
            str4 = str21;
            deviceInfo2 = deviceInfo3;
            smartTimeStyleMatchRequest2 = smartTimeStyleMatchRequest3;
            str = str9;
            str2 = str10;
            str17 = str8;
            i = 2;
            i2 = 1;
            i3 = 0;
            str18 = str11;
            arrayList2 = arrayList3;
            deviceInfo = deviceInfo2;
            if (it.hasNext()) {
            }
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i19 = defaultSmartTimeStyleMatcher$matchInternal$1.I$2;
            int i20 = defaultSmartTimeStyleMatcher$matchInternal$1.I$1;
            int i21 = defaultSmartTimeStyleMatcher$matchInternal$1.I$0;
            String str22 = (String) defaultSmartTimeStyleMatcher$matchInternal$1.L$13;
            TemplateImageItem templateImageItem2 = (TemplateImageItem) defaultSmartTimeStyleMatcher$matchInternal$1.L$12;
            Iterator it4 = (Iterator) defaultSmartTimeStyleMatcher$matchInternal$1.L$10;
            Object obj7 = (Iterable) defaultSmartTimeStyleMatcher$matchInternal$1.L$9;
            co2 co2Var9 = (co2) defaultSmartTimeStyleMatcher$matchInternal$1.L$8;
            co2 co2Var10 = (co2) defaultSmartTimeStyleMatcher$matchInternal$1.L$7;
            deviceInfo2 = (Proto.DeviceInfo) defaultSmartTimeStyleMatcher$matchInternal$1.L$6;
            ?? r22 = (List) defaultSmartTimeStyleMatcher$matchInternal$1.L$5;
            ?? r23 = (List) defaultSmartTimeStyleMatcher$matchInternal$1.L$4;
            String str23 = (String) defaultSmartTimeStyleMatcher$matchInternal$1.L$3;
            String str24 = (String) defaultSmartTimeStyleMatcher$matchInternal$1.L$2;
            Collection collection3 = (List) defaultSmartTimeStyleMatcher$matchInternal$1.L$1;
            SmartTimeStyleMatchRequest smartTimeStyleMatchRequest4 = (SmartTimeStyleMatchRequest) defaultSmartTimeStyleMatcher$matchInternal$1.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                str7 = "] imageKey=";
                str6 = "match[";
                str5 = "SmartTimeStyleMatcher";
                str8 = "layout-v6-smart-layout-chain";
                objA = obj2;
                co2Var3 = co2Var10;
                i6 = i19;
                arrayList7 = r22;
                arrayList6 = r23;
            } catch (Exception e2) {
                str8 = "layout-v6-smart-layout-chain";
                DefaultSmartTimeStyleMatcher$matchInternal$1 defaultSmartTimeStyleMatcher$matchInternal$14 = defaultSmartTimeStyleMatcher$matchInternal$1;
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder();
                str9 = "match[";
                sb.append(str9);
                sb.append(i19);
                str10 = "] imageKey=";
                sb.append(str10);
                sb.append(str22);
                sb.append(" chain failed: ");
                sb.append(message);
                str11 = "SmartTimeStyleMatcher";
                hnp.b(str11, sb.toString());
                templateImageItem = templateImageItem2;
                defaultSmartTimeStyleMatcher$matchInternal$13 = defaultSmartTimeStyleMatcher$matchInternal$14;
                sLRsp = null;
                str22 = str22;
                i7 = i19;
                arrayList3 = r22;
                arrayList4 = r23;
                str12 = str24;
            }
            try {
            } catch (Exception e3) {
                e = e3;
                String str25 = str22;
                defaultSmartTimeStyleMatcher$matchInternal$12 = defaultSmartTimeStyleMatcher$matchInternal$1;
                ArrayList arrayList13 = arrayList7;
                ArrayList arrayList14 = arrayList6;
                int i22 = i6;
                co2Var10 = co2Var3;
                String message2 = e.getMessage();
                StringBuilder sb2 = new StringBuilder();
                str9 = str6;
                sb2.append(str9);
                sb2.append(i22);
                str10 = str7;
                sb2.append(str10);
                sb2.append(str25);
                sb2.append(" chain failed: ");
                sb2.append(message2);
                str11 = str5;
                hnp.b(str11, sb2.toString());
                templateImageItem = templateImageItem2;
                defaultSmartTimeStyleMatcher$matchInternal$13 = defaultSmartTimeStyleMatcher$matchInternal$12;
                sLRsp = null;
                str22 = str25;
                i7 = i22;
                arrayList3 = arrayList13;
                arrayList4 = arrayList14;
                str12 = str24;
                if (sLRsp != null) {
                }
                arrayList = arrayList4;
                obj = obj7;
                defaultSmartTimeStyleMatcher$matchInternal$12 = defaultSmartTimeStyleMatcher$matchInternal$13;
                co2Var = co2Var10;
                i4 = i9;
                str3 = str23;
                collection = collection3;
                smartTimeStyleMatchRequest2 = smartTimeStyleMatchRequest4;
                co2Var2 = co2Var4;
                str4 = str16;
                it = it4;
                i5 = i10;
                str = str9;
                str2 = str10;
                str17 = str8;
                i = 2;
                i2 = 1;
                i3 = 0;
                str18 = str11;
                arrayList2 = arrayList3;
                deviceInfo = deviceInfo2;
                if (it.hasNext()) {
                }
            }
            defaultSmartTimeStyleMatcher$matchInternal$13 = defaultSmartTimeStyleMatcher$matchInternal$1;
            templateImageItem = templateImageItem2;
            i7 = i6;
            str9 = str6;
            str11 = str5;
            sLRsp = (SLRsp) objA;
            co2Var10 = co2Var3;
            str10 = str7;
            arrayList3 = arrayList7;
            str12 = str24;
            arrayList4 = arrayList6;
            if (sLRsp != null) {
                arrayList4.add(defaultSmartTimeStyleMatcher.e(i7, str22, "chain failed", str12));
                str16 = str12;
                i9 = i20;
                i10 = i21;
                co2Var4 = co2Var9;
            } else {
                String matchedTimeStyleId = sLRsp.getMatchedTimeStyleId();
                i9 = i20;
                String str26 = matchedTimeStyleId == null ? str12 : matchedTimeStyleId;
                SLRsp sLRsp2 = sLRsp;
                if (matchedTimeStyleId == null) {
                    i10 = i21;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str9);
                    sb3.append(i7);
                    sb3.append(str10);
                    sb3.append(str22);
                    co2Var4 = co2Var9;
                    sb3.append(" style match failed, fallback defaultStyleId=");
                    sb3.append(str12);
                    hnp.b(str11, sb3.toString());
                } else {
                    i10 = i21;
                    co2Var4 = co2Var9;
                    hnp.d(str11, str9 + i7 + str10 + str22 + " matchedStyleId=" + matchedTimeStyleId + " reason=POSITION_DIRECT");
                }
                arrayList4.add(new MatchedTimeStyleItem(str22, str26, matchedTimeStyleId != null ? "POSITION_DIRECT" : "FALLBACK", null));
                str16 = str12;
                arrayList3.add(new SmartTimeImageUpdate(str22, TemplateImageItem.validBitmap$default(sLRsp2.getImageItem(), null, 1, null)));
                hnp.d(str11, str9 + i7 + str10 + str22 + " widgetId=" + templateImageItem.getWidgetId() + " matchedStyleId=" + str26 + " bgPath=" + sLRsp2.getImageItem().getBgPath() + " fgPath=" + sLRsp2.getImageItem().getFgPath());
            }
            arrayList = arrayList4;
            obj = obj7;
            defaultSmartTimeStyleMatcher$matchInternal$12 = defaultSmartTimeStyleMatcher$matchInternal$13;
            co2Var = co2Var10;
            i4 = i9;
            str3 = str23;
            collection = collection3;
            smartTimeStyleMatchRequest2 = smartTimeStyleMatchRequest4;
            co2Var2 = co2Var4;
            str4 = str16;
            it = it4;
            i5 = i10;
            str = str9;
            str2 = str10;
            str17 = str8;
            i = 2;
            i2 = 1;
            i3 = 0;
            str18 = str11;
            arrayList2 = arrayList3;
            deviceInfo = deviceInfo2;
            if (it.hasNext()) {
                Object next = it.next();
                str8 = str17;
                int i23 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str27 = str18;
                TemplateImageItem templateImageItem3 = (TemplateImageItem) next;
                String strA = r1n.a(templateImageItem3, i4);
                if (templateImageItem3.isVideoSlot()) {
                    Intrinsics.checkNotNull(deviceInfo);
                    List<TimeStyleChoice> listA2 = smartTimeStyleMatchRequest2.a();
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$0 = smartTimeStyleMatchRequest2;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$1 = SpillingKt.nullOutSpilledVariable(collection);
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$2 = str4;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$3 = str3;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$4 = arrayList;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$5 = arrayList2;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$6 = deviceInfo;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$7 = co2Var;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$8 = co2Var2;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$9 = SpillingKt.nullOutSpilledVariable(obj);
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$10 = it;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$11 = SpillingKt.nullOutSpilledVariable(next);
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$12 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$13 = SpillingKt.nullOutSpilledVariable(strA);
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$0 = i5;
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$1 = i23;
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$2 = i4;
                    co2 co2Var11 = co2Var;
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$3 = i3;
                    defaultSmartTimeStyleMatcher$matchInternal$12.label = i2;
                    String str28 = str2;
                    ArrayList arrayList15 = arrayList2;
                    String str29 = str4;
                    int i24 = i5;
                    String str30 = str;
                    if (g(i4, strA, templateImageItem3, str3, deviceInfo, listA2, co2Var2, arrayList, defaultSmartTimeStyleMatcher$matchInternal$12) != coroutine_suspended) {
                        SmartTimeStyleMatchRequest smartTimeStyleMatchRequest5 = smartTimeStyleMatchRequest2;
                        Proto.DeviceInfo deviceInfo4 = deviceInfo;
                        i5 = i24;
                        obj = obj;
                        co2Var2 = co2Var2;
                        co2Var = co2Var11;
                        arrayList = arrayList;
                        str10 = str28;
                        str9 = str30;
                        str11 = str27;
                        arrayList3 = arrayList15;
                        defaultSmartTimeStyleMatcher$matchInternal$12 = defaultSmartTimeStyleMatcher$matchInternal$12;
                        it = it;
                        i4 = i23;
                        str4 = str29;
                        deviceInfo2 = deviceInfo4;
                        smartTimeStyleMatchRequest2 = smartTimeStyleMatchRequest5;
                        str = str9;
                        str2 = str10;
                        str17 = str8;
                        i = 2;
                        i2 = 1;
                        i3 = 0;
                        str18 = str11;
                        arrayList2 = arrayList3;
                        deviceInfo = deviceInfo2;
                        if (it.hasNext()) {
                            ArrayList arrayList16 = arrayList2;
                            hnp.d(str18, "match done matched=" + arrayList.size() + " imageUpdates=" + arrayList16.size());
                            return new SmartTimeStyleMatchResult(arrayList, CollectionsKt.emptyList(), arrayList16, str17);
                        }
                    }
                } else {
                    str7 = str2;
                    co2 co2Var12 = co2Var;
                    ArrayList arrayList17 = arrayList2;
                    String str31 = str4;
                    int i25 = i4;
                    int i26 = i5;
                    str6 = str;
                    str5 = str27;
                    defaultSmartTimeStyleMatcher = this;
                    try {
                    } catch (Exception e4) {
                        e = e4;
                        i6 = i25;
                        str13 = strA;
                        str14 = str3;
                        i8 = i23;
                        arrayList5 = arrayList17;
                        co2Var3 = co2Var12;
                        str15 = str31;
                    }
                    TemplateImageItem templateImageItemH = defaultSmartTimeStyleMatcher.h(TemplateImageItem.validBitmap$default(templateImageItem3, null, i2, null));
                    Intrinsics.checkNotNull(deviceInfo);
                    str14 = str3;
                    Proto.DeviceInfo deviceInfo5 = deviceInfo;
                    SLReq sLReq = new SLReq(templateImageItemH, str14, deviceInfo5, smartTimeStyleMatchRequest2.a(), false, null, null, null, null, null, 992, null);
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$0 = smartTimeStyleMatchRequest2;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$1 = SpillingKt.nullOutSpilledVariable(collection);
                    str15 = str31;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$2 = str15;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$3 = str3;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$4 = arrayList;
                    arrayList5 = arrayList17;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$5 = arrayList5;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$6 = deviceInfo;
                    co2Var3 = co2Var12;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$7 = co2Var3;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$8 = co2Var2;
                    str14 = str3;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$9 = SpillingKt.nullOutSpilledVariable(obj);
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$10 = it;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$11 = SpillingKt.nullOutSpilledVariable(next);
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$12 = templateImageItem3;
                    defaultSmartTimeStyleMatcher$matchInternal$12.L$13 = strA;
                    int i27 = i26;
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$0 = i27;
                    str13 = strA;
                    i8 = i23;
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$1 = i8;
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$2 = i25;
                    i6 = i25;
                    defaultSmartTimeStyleMatcher$matchInternal$12.I$3 = 0;
                    defaultSmartTimeStyleMatcher$matchInternal$12.label = i;
                    objA = co2Var3.a(sLReq, defaultSmartTimeStyleMatcher$matchInternal$12);
                    if (objA != coroutine_suspended) {
                        str24 = str15;
                        arrayList6 = arrayList;
                        smartTimeStyleMatchRequest4 = smartTimeStyleMatchRequest2;
                        arrayList7 = arrayList5;
                        it4 = it;
                        str23 = str14;
                        obj7 = obj;
                        collection3 = collection;
                        i21 = i27;
                        deviceInfo2 = deviceInfo;
                        co2Var9 = co2Var2;
                        templateImageItem2 = templateImageItem3;
                        i20 = i8;
                        defaultSmartTimeStyleMatcher$matchInternal$1 = defaultSmartTimeStyleMatcher$matchInternal$12;
                        str22 = str13;
                        defaultSmartTimeStyleMatcher$matchInternal$13 = defaultSmartTimeStyleMatcher$matchInternal$1;
                        templateImageItem = templateImageItem2;
                        i7 = i6;
                        str9 = str6;
                        str11 = str5;
                        sLRsp = (SLRsp) objA;
                        co2Var10 = co2Var3;
                        str10 = str7;
                        arrayList3 = arrayList7;
                        str12 = str24;
                        arrayList4 = arrayList6;
                        if (sLRsp != null) {
                        }
                        arrayList = arrayList4;
                        obj = obj7;
                        defaultSmartTimeStyleMatcher$matchInternal$12 = defaultSmartTimeStyleMatcher$matchInternal$13;
                        co2Var = co2Var10;
                        i4 = i9;
                        str3 = str23;
                        collection = collection3;
                        smartTimeStyleMatchRequest2 = smartTimeStyleMatchRequest4;
                        co2Var2 = co2Var4;
                        str4 = str16;
                        it = it4;
                        i5 = i10;
                        str = str9;
                        str2 = str10;
                        str17 = str8;
                        i = 2;
                        i2 = 1;
                        i3 = 0;
                        str18 = str11;
                        arrayList2 = arrayList3;
                        deviceInfo = deviceInfo2;
                        if (it.hasNext()) {
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i, String str, TemplateImageItem templateImageItem, String str2, Proto.DeviceInfo deviceInfo, List<TimeStyleChoice> list, co2<SLReq, SLRsp> co2Var, List<MatchedTimeStyleItem> list2, Continuation<? super Unit> continuation) {
        DefaultSmartTimeStyleMatcher$matchVideoCover$1 defaultSmartTimeStyleMatcher$matchVideoCover$1;
        List<MatchedTimeStyleItem> list3;
        SLReq sLReq;
        SLRsp sLRsp;
        String matchedTimeStyleId;
        int i2 = i;
        String str3 = str;
        if (continuation instanceof DefaultSmartTimeStyleMatcher$matchVideoCover$1) {
            defaultSmartTimeStyleMatcher$matchVideoCover$1 = (DefaultSmartTimeStyleMatcher$matchVideoCover$1) continuation;
            int i3 = defaultSmartTimeStyleMatcher$matchVideoCover$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultSmartTimeStyleMatcher$matchVideoCover$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultSmartTimeStyleMatcher$matchVideoCover$1 = new DefaultSmartTimeStyleMatcher$matchVideoCover$1(this, continuation);
            }
        }
        Object objA = defaultSmartTimeStyleMatcher$matchVideoCover$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = defaultSmartTimeStyleMatcher$matchVideoCover$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!INSTANCE.a(templateImageItem)) {
                hnp.d("SmartTimeStyleMatcher", "match[" + i2 + "] skip video no cover imageKey=" + str3 + " cover=" + templateImageItem.getCover());
                return Unit.INSTANCE;
            }
            TemplateImageItem templateImageItemH = h(TemplateImageItem.validBitmap$default(templateImageItem, null, 1, null));
            Bitmap origin = templateImageItemH.getOrigin();
            if (origin == null || origin.isRecycled() || origin.getWidth() <= 0 || origin.getHeight() <= 0) {
                hnp.d("SmartTimeStyleMatcher", "match[" + i2 + "] skip video cover undecodable imageKey=" + str3);
                return Unit.INSTANCE;
            }
            try {
                sLReq = new SLReq(templateImageItemH, str2, deviceInfo, list, false, null, null, null, null, null, 992, null);
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$0 = str3;
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$3 = SpillingKt.nullOutSpilledVariable(deviceInfo);
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$4 = SpillingKt.nullOutSpilledVariable(list);
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$5 = SpillingKt.nullOutSpilledVariable(co2Var);
                list3 = list2;
            } catch (Exception e) {
                e = e;
                list3 = list2;
                hnp.b("SmartTimeStyleMatcher", "match[" + i2 + "] video cover chain failed imageKey=" + str3 + ": " + e.getMessage());
                sLRsp = null;
                if (sLRsp != null) {
                    matchedTimeStyleId = null;
                }
                if (matchedTimeStyleId != null) {
                }
            }
            try {
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$6 = list3;
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItemH);
                defaultSmartTimeStyleMatcher$matchVideoCover$1.L$8 = SpillingKt.nullOutSpilledVariable(origin);
                defaultSmartTimeStyleMatcher$matchVideoCover$1.I$0 = i2;
                defaultSmartTimeStyleMatcher$matchVideoCover$1.label = 1;
                objA = co2Var.a(sLReq, defaultSmartTimeStyleMatcher$matchVideoCover$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sLRsp = (SLRsp) objA;
            } catch (Exception e2) {
                e = e2;
                hnp.b("SmartTimeStyleMatcher", "match[" + i2 + "] video cover chain failed imageKey=" + str3 + ": " + e.getMessage());
                sLRsp = null;
                if (sLRsp != null) {
                }
                if (matchedTimeStyleId != null) {
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = defaultSmartTimeStyleMatcher$matchVideoCover$1.I$0;
            List<MatchedTimeStyleItem> list4 = (List) defaultSmartTimeStyleMatcher$matchVideoCover$1.L$6;
            String str4 = (String) defaultSmartTimeStyleMatcher$matchVideoCover$1.L$0;
            try {
                ResultKt.throwOnFailure(objA);
                list3 = list4;
                str3 = str4;
                sLRsp = (SLRsp) objA;
            } catch (Exception e3) {
                e = e3;
                list3 = list4;
                str3 = str4;
                hnp.b("SmartTimeStyleMatcher", "match[" + i2 + "] video cover chain failed imageKey=" + str3 + ": " + e.getMessage());
                sLRsp = null;
                if (sLRsp != null) {
                }
                if (matchedTimeStyleId != null) {
                }
            }
        }
        if (sLRsp != null || (matchedTimeStyleId = sLRsp.getMatchedTimeStyleId()) == null || StringsKt.isBlank(matchedTimeStyleId)) {
            matchedTimeStyleId = null;
        }
        if (matchedTimeStyleId != null) {
            hnp.d("SmartTimeStyleMatcher", "match[" + i2 + "] video cover no timeSide hit, keep original time style imageKey=" + str3);
            return Unit.INSTANCE;
        }
        list3.add(new MatchedTimeStyleItem(str3, matchedTimeStyleId, "POSITION_DIRECT", null));
        hnp.d("SmartTimeStyleMatcher", "match[" + i2 + "] video cover matched imageKey=" + str3 + " matchedStyleId=" + matchedTimeStyleId);
        return Unit.INSTANCE;
    }

    public final TemplateImageItem h(TemplateImageItem item) {
        return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -134217729, -249, 3, null);
    }
}
