package com.heytap.health.watchface.provider.nfc;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coloros.sceneservice.BuildConfig;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallRecordParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.state.TemplateUiStateDefaultsMerger;
import com.oplus.aiunit.vision.ApplyEnv;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.LangDesc;
import com.oplus.aiunit.vision.NfcImageProcessResult;
import com.oplus.aiunit.vision.NfcPackEnv;
import com.oplus.aiunit.vision.NfcPackResult;
import com.oplus.aiunit.vision.Patch;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateImageState;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import com.oplus.aiunit.vision.ah5;
import com.oplus.aiunit.vision.ctc;
import com.oplus.aiunit.vision.ep7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.rum;
import com.oplus.aiunit.vision.sz3;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.v4n;
import com.oplus.aiunit.vision.wqa;
import com.oplus.aiunit.vision.wum;
import java.io.File;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0006J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010\tJ\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020\u00152\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/TemplateNfcShareAction;", "Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", "<init>", "()V", "", TtmlNode.TAG_P, "()Ljava/lang/String;", "", "x", "()Z", "", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "watchFaces", "", "k", "(Ljava/util/List;)I", "B", "()I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.STREAMING_FORMAT_SS, "n", "", "C", "v", "process", "status", "S", "(II)Ljava/lang/String;", "msgId", "Lcom/heytap/health/watchface/provider/nfc/ShareDataReq;", "sendDataReq", "Lcom/oplus/aiunit/vision/qsc;", "imageResult", "Lcom/oplus/aiunit/vision/ssc;", "env", "Lcom/oplus/aiunit/vision/tsc;", "M", "(ILcom/heytap/health/watchface/provider/nfc/ShareDataReq;Lcom/oplus/aiunit/vision/qsc;Lcom/oplus/aiunit/vision/ssc;)Lcom/oplus/aiunit/vision/tsc;", "y", "Ljava/util/Locale;", CityBean.LOCALE, ExifInterface.LONGITUDE_WEST, "(Ljava/util/Locale;)Ljava/lang/String;", "Ljava/io/File;", "packRoot", "installResPath", "X", "(Ljava/io/File;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateNfcShareAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateNfcShareAction.kt\ncom/heytap/health/watchface/provider/nfc/TemplateNfcShareAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1788#2,4:313\n1#3:317\n*S KotlinDebug\n*F\n+ 1 TemplateNfcShareAction.kt\ncom/heytap/health/watchface/provider/nfc/TemplateNfcShareAction\n*L\n50#1:313,4\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateNfcShareAction extends BaseNfcShareAction {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/TemplateNfcShareAction$a;", "", "<init>", "()V", "", "packageName", IDeviceEvent.FLAG_MAC, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "WF_VERSION", "NFC_TEMPLATE_ID", "TEMPLATE_CONFIG_FILE", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.provider.nfc.TemplateNfcShareAction$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull String packageName, @Nullable String mac) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Uri.Builder builderAppendQueryParameter = Uri.parse("healthap://app/path=432").buildUpon().appendQueryParameter("extra_package_name", packageName);
            if (mac != null && mac.length() != 0) {
                builderAppendQueryParameter.appendQueryParameter("currentMac", mac);
            }
            String string = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public Companion() {
        }
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    public int A() {
        return 6;
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    public int B() {
        return Integer.MAX_VALUE;
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    public void C() {
        String mCurrentMac = getMCurrentMac();
        if (mCurrentMac == null || mCurrentMac.length() == 0) {
            hnp.g("TemplateNfcShareAction", "onBeforeProcessImages skip NfcTouchStartNotify: mac is empty");
            return;
        }
        hnp.d("TemplateNfcShareAction", "onBeforeProcessImages NfcTouchStartNotify result=" + ctc.a.a(mCurrentMac));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, com.oplus.aiunit.vision.x2n] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, com.oplus.aiunit.vision.x2n] */
    /* JADX WARN: Type inference failed for: r5v46, types: [T, com.oplus.aiunit.vision.x2n] */
    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    @NotNull
    public NfcPackResult M(int msgId, @NotNull ShareDataReq sendDataReq, @NotNull NfcImageProcessResult imageResult, @NotNull NfcPackEnv env) throws Throwable {
        Intrinsics.checkNotNullParameter(sendDataReq, "sendDataReq");
        Intrinsics.checkNotNullParameter(imageResult, "imageResult");
        Intrinsics.checkNotNullParameter(env, "env");
        String strGenerateWfUnique = BaseWatchFaceBean.generateWfUnique(getMNfcPackageName());
        Context contextA = jf8.a();
        qnm qnmVar = (qnm) BuildersKt__BuildersKt.runBlocking$default(null, new TemplateNfcShareAction$packWatchFace$template$1(contextA, tkp.a(getMCurrentMac()).B5(), null), 1, null);
        q1n q1nVar = q1n.a;
        String strK = env.getStoreHelper().K();
        Intrinsics.checkNotNullExpressionValue(strK, "getTemplateTempDirPath(...)");
        File fileU = q1nVar.u(strK, getMNfcPackageName(), qnmVar.j());
        List<TemplateImageItem> listA = NfcTemplateSlotImageLander.a.a(imageResult, fileU, env.getScreenWidth(), env.getScreenHeight(), env.getBaseCachePath());
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) listA);
        String bgPath = templateImageItem != null ? templateImageItem.getBgPath() : null;
        if (bgPath == null) {
            bgPath = "";
        }
        String str = bgPath;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? H = TemplateUiStateDefaultsMerger.a.h(qnmVar, new TemplateUiState(null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048575, null));
        objectRef.element = H;
        objectRef.element = TemplateUiState.b(H, null, null, null, new TemplateImageState(listA), null, null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048567, null);
        TemplateTimeState templateTimeStateB = m2n.b(new ah5(), qnmVar, ((TemplateUiState) objectRef.element).getTimeRender().f(), null, null, 12, null);
        if (templateTimeStateB != null) {
            T t = objectRef.element;
            objectRef.element = TemplateUiState.b((TemplateUiState) t, null, null, null, null, ((TemplateUiState) t).getTimeRender().h(templateTimeStateB), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
        } else {
            hnp.g("TemplateNfcShareAction", "packWatchFace time resolve failed styleId=" + ((TemplateUiState) objectRef.element).getTimeRender().f().getTimeStyleId());
        }
        String str2 = (String) BuildersKt__BuildersKt.runBlocking$default(null, new TemplateNfcShareAction$packWatchFace$coverTempPath$1(contextA, qnmVar, objectRef, fileU, this, env, null), 1, null);
        String str3 = StringsKt.isBlank(str2) ? str : str2;
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String strW = W(US);
        Locale CHINESE = Locale.CHINESE;
        Intrinsics.checkNotNullExpressionValue(CHINESE, "CHINESE");
        String strW2 = W(CHINESE);
        Locale TRADITIONAL_CHINESE = Locale.TRADITIONAL_CHINESE;
        Intrinsics.checkNotNullExpressionValue(TRADITIONAL_CHINESE, "TRADITIONAL_CHINESE");
        String strW3 = W(TRADITIONAL_CHINESE);
        Locale TAIWAN = Locale.TAIWAN;
        Intrinsics.checkNotNullExpressionValue(TAIWAN, "TAIWAN");
        LangDesc langDesc = new LangDesc(strW, strW2, strW3, W(TAIWAN));
        String mNfcPackageName = getMNfcPackageName();
        String strG = env.getStoreHelper().G();
        Intrinsics.checkNotNullExpressionValue(strG, "getTemplateRootDir(...)");
        String strK2 = env.getStoreHelper().K();
        Intrinsics.checkNotNullExpressionValue(strK2, "getTemplateTempDirPath(...)");
        String strE = env.getStoreHelper().E();
        Intrinsics.checkNotNullExpressionValue(strE, "getTemplateOutDirPath(...)");
        ApplyExportResult applyExportResult = (ApplyExportResult) BuildersKt__BuildersKt.runBlocking$default(null, new TemplateNfcShareAction$packWatchFace$exportResult$1(contextA, qnmVar, objectRef, new ApplyEnv(mNfcPackageName, str3, str3, strG, strK2, strE, langDesc, null, Patch.INSTANCE.a(), null, "template.json", false, false, true, null, getMCurrentMac(), 22656, null), null), 1, null);
        if (StringsKt.isBlank(applyExportResult.getOutResPath())) {
            throw new IllegalStateException("template nfc export failed, blank outResPath");
        }
        X(new File(env.getStoreHelper().E(), getMNfcPackageName()), applyExportResult.getOutResPath());
        String absolutePath = new File(env.getStoreHelper().E(), getMNfcPackageName() + "/images/preview.png").getAbsolutePath();
        String str4 = new File(absolutePath).exists() ? absolutePath : !StringsKt.isBlank(str3) ? str3 : str;
        int iCoerceIn = (int) RangesKt.coerceIn(ep7.k(applyExportResult.getOutResPath()), 0L, 2147483647L);
        String absolutePath2 = new File(env.getStoreHelper().E(), getMNfcPackageName()).getAbsolutePath();
        if (!new File(absolutePath2).exists()) {
            absolutePath2 = null;
        }
        String strJ = qnmVar.j();
        String mNfcPackageName2 = getMNfcPackageName();
        String dataSourceCategoryId = ((TemplateUiState) objectRef.element).getDataSourceCategoryId();
        String selectedTextSlotId = ((TemplateUiState) objectRef.element).getSelectedTextSlotId();
        List<TemplateImageItem> listE = wum.a.e(applyExportResult.b(), absolutePath2);
        TemplateTimeState templateTimeStateF = ((TemplateUiState) objectRef.element).getTimeRender().f();
        List<TemplateTextState> listO = ((TemplateUiState) objectRef.element).o();
        List<TemplateWidgetSlotState> listB = ((TemplateUiState) objectRef.element).getWidget().b();
        TemplateFrameItem selectedItem = ((TemplateUiState) objectRef.element).getFrame().getSelectedItem();
        String strE2 = GsonUtil.e(new TemplateInstallConfig(strJ, "template.json", mNfcPackageName2, dataSourceCategoryId, selectedTextSlotId, listE, templateTimeStateF, listO, listB, selectedItem != null ? selectedItem.getId() : null, null, true, null, null, 13312, null));
        String mNfcPackageName3 = getMNfcPackageName();
        String outResPath = applyExportResult.getOutResPath();
        Intrinsics.checkNotNull(str4);
        Intrinsics.checkNotNull(strE2);
        TemplateInstallRecordParams templateInstallRecordParams = new TemplateInstallRecordParams(mNfcPackageName3, outResPath, str4, strE2, 12, nva.a.e(qnmVar));
        String str5 = str4;
        String strA = INSTANCE.a(getMNfcPackageName(), getMCurrentMac());
        hnp.d("TemplateNfcShareAction", "packWatchFace template=" + qnmVar.j() + " pkg=" + getMNfcPackageName() + " scopedRoot=" + fileU.getAbsolutePath() + " items=" + listA.size() + " coverTemp=" + str2 + " installPreview=" + str5 + " out=" + applyExportResult.getOutResPath() + " deepLink=" + strA);
        String outResPath2 = applyExportResult.getOutResPath();
        String mNfcPackageName4 = getMNfcPackageName();
        Intrinsics.checkNotNull(strGenerateWfUnique);
        return new NfcPackResult(outResPath2, mNfcPackageName4, strGenerateWfUnique, BuildConfig.VERSION_NAME, str5, iCoerceIn, new rum(templateInstallRecordParams), strA);
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    @NotNull
    public String S(int process, int status) {
        if (status == 1 && process <= 24) {
            return "";
        }
        String mNfcPackageName = getMNfcPackageName();
        if (mNfcPackageName == null || mNfcPackageName.length() == 0) {
            hnp.g("TemplateNfcShareAction", "resolveApplyingDeepLink packageName empty, fallback to bare deep link");
            return "healthap://app/path=432";
        }
        String strA = INSTANCE.a(mNfcPackageName, getMCurrentMac());
        hnp.a("TemplateNfcShareAction", "resolveApplyingDeepLink process=" + process + " status=" + status + " deepLink=" + strA);
        return strA;
    }

    public final String W(Locale locale) {
        wqa wqaVar = wqa.a;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        return wqaVar.b(contextA, R$string.watch_face_template_wf_name, locale);
    }

    public final void X(File packRoot, String installResPath) throws Throwable {
        Object objM4889constructorimpl;
        if (v4n.a.a(packRoot)) {
            File file = new File(packRoot, "language_watchface_name.json");
            hnp.a("TemplateNfcShareAction", "packWatchFace delete=" + file.delete() + " file=" + file + " ");
        }
        File file2 = new File(installResPath);
        if (!file2.isFile()) {
            throw new IllegalStateException("nfc install package missing: " + installResPath);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ZipFile zipFile = new ZipFile(file2);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (!Intrinsics.areEqual(zipEntryNextElement.getName(), "language_watchface_name.json")) {
                        String name = zipEntryNextElement.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!StringsKt.endsWith$default(name, "/language_watchface_name.json", false, 2, (Object) null)) {
                        }
                    }
                    throw new IllegalStateException("nfc install package still contains language_watchface_name.json: " + file2.getAbsolutePath());
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(zipFile, null);
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.TRUE);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            ((Boolean) objM4889constructorimpl).getClass();
            hnp.d("TemplateNfcShareAction", "nfc verified language_watchface_name.json absent in packRoot and archive out=" + installResPath);
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            if (thM4892exceptionOrNullimpl instanceof IllegalStateException) {
                throw thM4892exceptionOrNullimpl;
            }
            hnp.a("TemplateNfcShareAction", "nfc archive verify skipped path=" + installResPath + " reason=" + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    public int k(@NotNull List<? extends BaseWatchFaceBean> watchFaces) {
        Intrinsics.checkNotNullParameter(watchFaces, "watchFaces");
        List<? extends BaseWatchFaceBean> list = watchFaces;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (sz3.a.s(((BaseWatchFaceBean) it.next()).getWfPkgName()) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    public int n() {
        return 12;
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    @NotNull
    public String p() {
        return "TemplateNfcShareAction";
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    @NotNull
    public String s() {
        return sz3.a.c();
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    @NotNull
    public String v() {
        return "healthap://app/path=431";
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    public boolean x() {
        return true;
    }

    @Override // com.heytap.health.watchface.provider.nfc.BaseNfcShareAction
    public boolean y() {
        return false;
    }
}
