package com.heytap.health.watchface.business.creation.category.template.debug;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.hnp;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u000214B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J6\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"J5\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010#2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010(J/\u0010+\u001a\u00020*2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u0004\u0018\u00010\b2\u0006\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/io/File;", "sourceDir", "", "deviceFlag", "Lkotlin/Result;", "d", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "treeUri", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;", "k", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;", "stagingRootPath", "templateId", "j", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "plan", "g", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/ContentResolver;", "resolver", "treeDocumentId", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;)Ljava/lang/String;", "parentDocumentId", "", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$a;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Ljava/util/List;", "Lkotlin/Pair;", "f", "(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Lkotlin/Pair;", "documentId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;", "destDir", "", "c", "(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/io/File;)V", "json", "e", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/Regex;", "b", "Lkotlin/text/Regex;", "TEMPLATE_ID_REGEX", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateDebugResourceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateDebugResourceHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,258:1\n1#2:259\n1869#3,2:260\n1869#3,2:262\n1869#3,2:264\n1869#3,2:266\n*S KotlinDebug\n*F\n+ 1 TemplateDebugResourceHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper\n*L\n76#1:260,2\n139#1:262,2\n194#1:264,2\n236#1:266,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateDebugResourceHelper {

    @NotNull
    public static final TemplateDebugResourceHelper a = new TemplateDebugResourceHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex TEMPLATE_ID_REGEX = new Regex("\"templateId\"\\s*:\\s*\"([^\"]*)\"");
    public static final int c = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$a;", "", "", "documentId", "displayName", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper$a, reason: from toString */
    public static final /* data */ class ChildDocument {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String documentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String mimeType;

        public ChildDocument(@NotNull String documentId, @NotNull String displayName, @NotNull String mimeType) {
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.documentId = documentId;
            this.displayName = displayName;
            this.mimeType = mimeType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDocumentId() {
            return this.documentId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChildDocument)) {
                return false;
            }
            ChildDocument childDocument = (ChildDocument) other;
            return Intrinsics.areEqual(this.documentId, childDocument.documentId) && Intrinsics.areEqual(this.displayName, childDocument.displayName) && Intrinsics.areEqual(this.mimeType, childDocument.mimeType);
        }

        public int hashCode() {
            return (((this.documentId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.mimeType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChildDocument(documentId=" + this.documentId + ", displayName=" + this.displayName + ", mimeType=" + this.mimeType + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;", "", "", "templateId", "configFileName", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper$b, reason: from toString */
    public static final /* data */ class ImportPlan {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String templateId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String configFileName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayName;

        public ImportPlan(@NotNull String templateId, @NotNull String configFileName, @NotNull String displayName) {
            Intrinsics.checkNotNullParameter(templateId, "templateId");
            Intrinsics.checkNotNullParameter(configFileName, "configFileName");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.templateId = templateId;
            this.configFileName = configFileName;
            this.displayName = displayName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getConfigFileName() {
            return this.configFileName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTemplateId() {
            return this.templateId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImportPlan)) {
                return false;
            }
            ImportPlan importPlan = (ImportPlan) other;
            return Intrinsics.areEqual(this.templateId, importPlan.templateId) && Intrinsics.areEqual(this.configFileName, importPlan.configFileName) && Intrinsics.areEqual(this.displayName, importPlan.displayName);
        }

        public int hashCode() {
            return (((this.templateId.hashCode() * 31) + this.configFileName.hashCode()) * 31) + this.displayName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImportPlan(templateId=" + this.templateId + ", configFileName=" + this.configFileName + ", displayName=" + this.displayName + ")";
        }
    }

    public final void c(ContentResolver resolver, Uri treeUri, String parentDocumentId, File destDir) throws FileNotFoundException {
        if (!destDir.exists()) {
            destDir.mkdirs();
        }
        for (ChildDocument childDocument : h(resolver, treeUri, parentDocumentId)) {
            if (Intrinsics.areEqual(childDocument.getMimeType(), "vnd.android.document/directory")) {
                a.c(resolver, treeUri, childDocument.getDocumentId(), new File(destDir, childDocument.getDisplayName()));
            } else {
                File file = new File(destDir, childDocument.getDisplayName());
                InputStream inputStreamOpenInputStream = resolver.openInputStream(DocumentsContract.buildDocumentUriUsingTree(treeUri, childDocument.getDocumentId()));
                if (inputStreamOpenInputStream != null) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    hnp.g("TemplateDebugResource", "skip unreadable file=" + childDocument.getDisplayName());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull Context context, @NotNull File file, @NotNull String str, @NotNull Continuation<? super Result<? extends File>> continuation) {
        TemplateDebugResourceHelper$exportDeviceResources$1 templateDebugResourceHelper$exportDeviceResources$1;
        if (continuation instanceof TemplateDebugResourceHelper$exportDeviceResources$1) {
            templateDebugResourceHelper$exportDeviceResources$1 = (TemplateDebugResourceHelper$exportDeviceResources$1) continuation;
            int i = templateDebugResourceHelper$exportDeviceResources$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateDebugResourceHelper$exportDeviceResources$1.label = i - Integer.MIN_VALUE;
            } else {
                templateDebugResourceHelper$exportDeviceResources$1 = new TemplateDebugResourceHelper$exportDeviceResources$1(this, continuation);
            }
        }
        Object objWithContext = templateDebugResourceHelper$exportDeviceResources$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateDebugResourceHelper$exportDeviceResources$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TemplateDebugResourceHelper$exportDeviceResources$2 templateDebugResourceHelper$exportDeviceResources$2 = new TemplateDebugResourceHelper$exportDeviceResources$2(str, file, context, null);
            templateDebugResourceHelper$exportDeviceResources$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            templateDebugResourceHelper$exportDeviceResources$1.L$1 = SpillingKt.nullOutSpilledVariable(file);
            templateDebugResourceHelper$exportDeviceResources$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
            templateDebugResourceHelper$exportDeviceResources$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, templateDebugResourceHelper$exportDeviceResources$2, templateDebugResourceHelper$exportDeviceResources$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    public final String e(String json) {
        List<String> groupValues;
        String str;
        MatchResult matchResultFind$default = Regex.find$default(TEMPLATE_ID_REGEX, json, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final Pair<String, String> f(ContentResolver resolver, Uri treeUri, String parentDocumentId) {
        InputStream inputStreamOpenInputStream;
        for (ChildDocument childDocument : h(resolver, treeUri, parentDocumentId)) {
            if (!Intrinsics.areEqual(childDocument.getMimeType(), "vnd.android.document/directory")) {
                String displayName = childDocument.getDisplayName();
                if (StringsKt.startsWith$default(displayName, "template", false, 2, (Object) null) && StringsKt.endsWith$default(displayName, ".json", false, 2, (Object) null) && (inputStreamOpenInputStream = resolver.openInputStream(DocumentsContract.buildDocumentUriUsingTree(treeUri, childDocument.getDocumentId()))) != null) {
                    try {
                        String text = TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, Charsets.UTF_8), 8192));
                        CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        if (text != null && !StringsKt.isBlank(text)) {
                            return TuplesKt.to(displayName, text);
                        }
                    } finally {
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull Context context, @NotNull Uri uri, @NotNull String str, @NotNull ImportPlan importPlan, @NotNull Continuation<? super Result<? extends File>> continuation) {
        TemplateDebugResourceHelper$importExternalTemplate$1 templateDebugResourceHelper$importExternalTemplate$1;
        if (continuation instanceof TemplateDebugResourceHelper$importExternalTemplate$1) {
            templateDebugResourceHelper$importExternalTemplate$1 = (TemplateDebugResourceHelper$importExternalTemplate$1) continuation;
            int i = templateDebugResourceHelper$importExternalTemplate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateDebugResourceHelper$importExternalTemplate$1.label = i - Integer.MIN_VALUE;
            } else {
                templateDebugResourceHelper$importExternalTemplate$1 = new TemplateDebugResourceHelper$importExternalTemplate$1(this, continuation);
            }
        }
        Object objWithContext = templateDebugResourceHelper$importExternalTemplate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateDebugResourceHelper$importExternalTemplate$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TemplateDebugResourceHelper$importExternalTemplate$2 templateDebugResourceHelper$importExternalTemplate$2 = new TemplateDebugResourceHelper$importExternalTemplate$2(context, uri, importPlan, str, null);
            templateDebugResourceHelper$importExternalTemplate$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            templateDebugResourceHelper$importExternalTemplate$1.L$1 = SpillingKt.nullOutSpilledVariable(uri);
            templateDebugResourceHelper$importExternalTemplate$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
            templateDebugResourceHelper$importExternalTemplate$1.L$3 = SpillingKt.nullOutSpilledVariable(importPlan);
            templateDebugResourceHelper$importExternalTemplate$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, templateDebugResourceHelper$importExternalTemplate$2, templateDebugResourceHelper$importExternalTemplate$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    public final List<ChildDocument> h(ContentResolver resolver, Uri treeUri, String parentDocumentId) {
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, parentDocumentId);
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = resolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("document_id");
            int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("_display_name");
            int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("mime_type");
            while (cursor2.moveToNext()) {
                String string = cursor2.getString(columnIndexOrThrow);
                if (string != null) {
                    String string2 = cursor2.getString(columnIndexOrThrow2);
                    String str = "";
                    if (string2 == null) {
                        string2 = "";
                    }
                    String string3 = cursor2.getString(columnIndexOrThrow3);
                    if (string3 != null) {
                        str = string3;
                    }
                    arrayList.add(new ChildDocument(string, string2, str));
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor, null);
            return arrayList;
        } finally {
        }
    }

    public final String i(ContentResolver resolver, Uri treeUri, String documentId) {
        Cursor cursorQuery = resolver.query(DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId), new String[]{"_display_name"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            if (!cursor2.moveToFirst()) {
                CloseableKt.closeFinally(cursor, null);
                return null;
            }
            String string = cursor2.getString(cursor2.getColumnIndexOrThrow("_display_name"));
            CloseableKt.closeFinally(cursor, null);
            return string;
        } finally {
        }
    }

    @NotNull
    public final File j(@NotNull String stagingRootPath, @NotNull String templateId) {
        Intrinsics.checkNotNullParameter(stagingRootPath, "stagingRootPath");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return new File(stagingRootPath, "external/" + templateId);
    }

    @Nullable
    public final ImportPlan k(@NotNull Context context, @NotNull Uri treeUri) {
        TemplateDebugResourceHelper templateDebugResourceHelper;
        Pair<String, String> pairF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(treeUri, "treeUri");
        ContentResolver contentResolver = context.getContentResolver();
        String treeDocumentId = DocumentsContract.getTreeDocumentId(treeUri);
        Intrinsics.checkNotNull(contentResolver);
        Intrinsics.checkNotNull(treeDocumentId);
        String strI = i(contentResolver, treeUri, treeDocumentId);
        if (strI == null) {
            strI = "";
        }
        Pair<String, String> pairF2 = f(contentResolver, treeUri, treeDocumentId);
        if (pairF2 != null) {
            String strComponent1 = pairF2.component1();
            String strE = a.e(pairF2.component2());
            if (strE == null) {
                strE = !StringsKt.isBlank(strI) ? strI : null;
            }
            if (strE != null && !StringsKt.isBlank(strE)) {
                if (StringsKt.isBlank(strI)) {
                    strI = strE;
                }
                return new ImportPlan(strE, strComponent1, strI);
            }
        }
        for (ChildDocument childDocument : h(contentResolver, treeUri, treeDocumentId)) {
            if (Intrinsics.areEqual(childDocument.getMimeType(), "vnd.android.document/directory") && (pairF = (templateDebugResourceHelper = a).f(contentResolver, treeUri, childDocument.getDocumentId())) != null) {
                String strComponent12 = pairF.component1();
                String strE2 = templateDebugResourceHelper.e(pairF.component2());
                if (strE2 == null) {
                    strE2 = childDocument.getDisplayName();
                }
                if (!StringsKt.isBlank(strE2)) {
                    return new ImportPlan(strE2, strComponent12, childDocument.getDisplayName());
                }
            }
        }
        return null;
    }

    public final String l(ContentResolver resolver, Uri treeUri, String treeDocumentId, ImportPlan plan) {
        Pair<String, String> pairF;
        Pair<String, String> pairF2 = f(resolver, treeUri, treeDocumentId);
        if (pairF2 == null || !Intrinsics.areEqual(pairF2.component1(), plan.getConfigFileName())) {
            for (ChildDocument childDocument : h(resolver, treeUri, treeDocumentId)) {
                if (Intrinsics.areEqual(childDocument.getMimeType(), "vnd.android.document/directory") && (pairF = a.f(resolver, treeUri, childDocument.getDocumentId())) != null && Intrinsics.areEqual(pairF.component1(), plan.getConfigFileName()) && (Intrinsics.areEqual(childDocument.getDisplayName(), plan.getDisplayName()) || Intrinsics.areEqual(childDocument.getDisplayName(), plan.getTemplateId()))) {
                    return childDocument.getDocumentId();
                }
            }
        }
        return treeDocumentId;
    }
}
