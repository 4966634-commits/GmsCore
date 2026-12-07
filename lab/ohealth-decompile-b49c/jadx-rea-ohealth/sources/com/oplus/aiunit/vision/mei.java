package com.oplus.aiunit.vision;

import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareApiException;
import com.heytap.health.watch.watchface.network.bean.share.PreSignUploadReq;
import com.heytap.health.watch.watchface.network.bean.share.PreSignUploadResp;
import com.heytap.health.watch.watchface.network.bean.share.ShareUploadFile;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\f\u0010\nJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010!\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/mei;", "", "<init>", "()V", "", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareUploadFile;", "files", "Lcom/oplus/aiunit/vision/lki;", "Lcom/oplus/aiunit/vision/iei;", "n", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/lki;", "Lcom/oplus/aiunit/vision/w0n;", "g", "session", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/w0n;)Lcom/oplus/aiunit/vision/lki;", TtmlNode.TAG_P, "(Ljava/util/List;)Lcom/oplus/aiunit/vision/iei;", "f", "(Ljava/util/List;)Lcom/heytap/health/watch/watchface/network/bean/share/ShareUploadFile;", "uploadFile", "", "j", "(Lcom/heytap/health/watch/watchface/network/bean/share/ShareUploadFile;)Ljava/lang/String;", "", "e", "(Lcom/heytap/health/watch/watchface/network/bean/share/ShareUploadFile;)Z", "Lcom/oplus/aiunit/vision/top;", "api", "Lcom/heytap/health/watch/watchface/network/bean/share/PreSignUploadResp;", "preSign", "contentMd5Base64", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/top;Lcom/heytap/health/watch/watchface/network/bean/share/PreSignUploadResp;Ljava/lang/String;Lcom/heytap/health/watch/watchface/network/bean/share/ShareUploadFile;)V", "Ljava/io/File;", "file", "d", "(Ljava/io/File;)Ljava/lang/String;", "fileName", "k", "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharePreSignUploader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharePreSignUploader.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/SharePreSignUploader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,245:1\n295#2,2:246\n1869#2,2:249\n295#2,2:251\n1#3:248\n*S KotlinDebug\n*F\n+ 1 SharePreSignUploader.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/SharePreSignUploader\n*L\n131#1:246,2\n167#1:249,2\n60#1:251,2\n*E\n"})
/* loaded from: classes2.dex */
public final class mei {
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TemplateSharePreSignSession h(mei meiVar, List list) throws NoSuchAlgorithmException {
        List<PreSignUploadResp> body;
        Object next;
        ShareUploadFile shareUploadFileF = meiVar.f(list);
        String strD = meiVar.d(shareUploadFileF.getFile());
        top topVar = (top) wop.b(top.class);
        String partId = shareUploadFileF.getPartId();
        ResponsesBody<List<PreSignUploadResp>> responsesBodyA = topVar.e(CollectionsKt.listOf(new PreSignUploadReq(4, "archive", shareUploadFileF.getFileName(), Long.valueOf(shareUploadFileF.getFile().length()), "zip", strD, partId, null))).a();
        Intrinsics.checkNotNullExpressionValue(responsesBodyA, "blockingFirst(...)");
        ResponsesBody<List<PreSignUploadResp>> responsesBody = responsesBodyA;
        if (responsesBody.getErrorCode() != 0 || (body = responsesBody.getBody()) == null || body.isEmpty()) {
            String message = responsesBody.getMessage();
            if (message == null) {
                message = "getPreSignUpload failed";
            }
            throw new IllegalStateException(message);
        }
        List<PreSignUploadResp> body2 = responsesBody.getBody();
        Intrinsics.checkNotNull(body2);
        Iterator<T> it = body2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PreSignUploadResp) next).getClientFileId(), partId)) {
                break;
            }
        }
        PreSignUploadResp preSignUploadResp = (PreSignUploadResp) next;
        if (preSignUploadResp == null) {
            List<PreSignUploadResp> body3 = responsesBody.getBody();
            Intrinsics.checkNotNull(body3);
            preSignUploadResp = (PreSignUploadResp) CollectionsKt.first((List) body3);
        }
        Long shareId = preSignUploadResp.getShareId();
        if (shareId == null) {
            throw new IllegalStateException("shareId missing after pre-sign");
        }
        long jLongValue = shareId.longValue();
        String uploadUrl = preSignUploadResp.getUploadUrl();
        if (uploadUrl == null) {
            uploadUrl = preSignUploadResp.getOcsUrl();
            if (uploadUrl == null || StringsKt.isBlank(uploadUrl)) {
                uploadUrl = null;
            }
            if (uploadUrl == null) {
                throw new IllegalStateException("pre-sign uploadUrl/ocsUrl empty");
            }
        } else {
            if (StringsKt.isBlank(uploadUrl)) {
                uploadUrl = null;
            }
            if (uploadUrl == null) {
            }
        }
        String str = uploadUrl;
        String string = StringsKt.trim((CharSequence) preSignUploadResp.getShareCode()).toString();
        if (string.length() <= 0) {
            string = null;
        }
        String ocsUrl = preSignUploadResp.getOcsUrl();
        String preUploadId = preSignUploadResp.getPreUploadId();
        String str2 = StringsKt.isBlank(preUploadId) ? null : preUploadId;
        String absolutePath = shareUploadFileF.getFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return new TemplateSharePreSignSession(jLongValue, string, str, ocsUrl, str2, absolutePath, shareUploadFileF.getFileName(), shareUploadFileF.getFile().length(), strD, 0L, 512, null);
    }

    public static final Unit m(TemplateSharePreSignSession templateSharePreSignSession, mei meiVar) {
        File file = new File(templateSharePreSignSession.getZipPath());
        if (!file.isFile() || file.length() <= 0) {
            throw new IllegalStateException("share zip missing: " + templateSharePreSignSession.getZipPath());
        }
        ShareUploadFile shareUploadFile = new ShareUploadFile(file, templateSharePreSignSession.getFileName(), "archive", "application/zip", null, 16, null);
        top topVar = (top) wop.b(top.class);
        Intrinsics.checkNotNull(topVar);
        String uploadUrl = templateSharePreSignSession.getUploadUrl();
        long shareId = templateSharePreSignSession.getShareId();
        String preUploadId = templateSharePreSignSession.getPreUploadId();
        if (preUploadId == null) {
            preUploadId = "";
        }
        meiVar.i(topVar, new PreSignUploadResp(preUploadId, uploadUrl, null, Long.valueOf(shareId), null, null, null, null, null, null, 1012, null), templateSharePreSignSession.getContentMd5Base64(), shareUploadFile);
        return Unit.INSTANCE;
    }

    public static final SharePreSignSession o(mei meiVar, List list) {
        return meiVar.p(list);
    }

    public final String d(File file) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i < 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                    return strEncodeToString;
                }
                if (i > 0) {
                    messageDigest.update(bArr, 0, i);
                }
            }
        } finally {
        }
    }

    public final boolean e(ShareUploadFile uploadFile) {
        if (Intrinsics.areEqual(uploadFile.getFileType(), "archive")) {
            return true;
        }
        return Intrinsics.areEqual(k(uploadFile.getFileName()), "zip");
    }

    public final ShareUploadFile f(List<ShareUploadFile> files) {
        if (files.size() == 1 && e((ShareUploadFile) CollectionsKt.first((List) files))) {
            return ShareUploadFile.copy$default((ShareUploadFile) CollectionsKt.first((List) files), null, "fullPackage.zip", "archive", "application/zip", null, 17, null);
        }
        File file = new File(jf8.a().getCacheDir(), "share_upload");
        file.mkdirs();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file2 = new File(file, "presign_pack_" + jCurrentTimeMillis);
        file2.mkdirs();
        File file3 = new File(file, "share_upload_" + jCurrentTimeMillis + ".zip");
        try {
            for (ShareUploadFile shareUploadFile : files) {
                if (!shareUploadFile.getFile().exists() || !shareUploadFile.getFile().isFile()) {
                    throw new IllegalStateException("upload file missing: " + shareUploadFile.getFileName());
                }
                File file4 = new File(file2, j(shareUploadFile));
                File parentFile = file4.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FilesKt.copyTo$default(shareUploadFile.getFile(), file4, true, 0, 4, null);
            }
            w1q w1qVar = w1q.a;
            String absolutePath = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = file3.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            w1qVar.a(absolutePath, absolutePath2);
            if (!file3.exists() || file3.length() <= 0) {
                throw new IllegalStateException("share zip package missing or empty");
            }
            hnp.d("SharePreSignUploader", "packToSingleZip fileCount=" + files.size() + " zipSize=" + file3.length());
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ShareUploadFile shareUploadFile2 = new ShareUploadFile(file3, "fullPackage.zip", "archive", "application/zip", string);
            ep7 ep7Var = ep7.a;
            String absolutePath3 = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
            ep7Var.i(absolutePath3);
            return shareUploadFile2;
        } catch (Throwable th) {
            ep7 ep7Var2 = ep7.a;
            String absolutePath4 = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
            ep7Var2.i(absolutePath4);
            throw th;
        }
    }

    @NotNull
    public final lki<TemplateSharePreSignSession> g(@NotNull final List<ShareUploadFile> files) {
        Intrinsics.checkNotNullParameter(files, "files");
        if (files.isEmpty()) {
            lki<TemplateSharePreSignSession> lkiVarM = lki.m(new IllegalArgumentException("upload files empty"));
            Intrinsics.checkNotNullExpressionValue(lkiVarM, "error(...)");
            return lkiVarM;
        }
        lki<TemplateSharePreSignSession> lkiVarY = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.lei
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mei.h(this.i, files);
            }
        }).y(mqh.d());
        Intrinsics.checkNotNullExpressionValue(lkiVarY, "subscribeOn(...)");
        return lkiVarY;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(top api, PreSignUploadResp preSign, String contentMd5Base64, ShareUploadFile uploadFile) {
        String uploadUrl = preSign.getUploadUrl();
        if (uploadUrl == null) {
            uploadUrl = preSign.getOcsUrl();
            if (uploadUrl == null || StringsKt.isBlank(uploadUrl)) {
                uploadUrl = null;
            }
            if (uploadUrl == null) {
                throw new IllegalStateException("pre-sign uploadUrl/ocsUrl empty");
            }
        } else {
            if (StringsKt.isBlank(uploadUrl)) {
                uploadUrl = null;
            }
            if (uploadUrl == null) {
            }
        }
        MediaType.Companion companion = MediaType.INSTANCE;
        String contentType = uploadFile.getContentType();
        if (contentType == null) {
            contentType = "application/zip";
        }
        Intrinsics.checkNotNullExpressionValue(api.a(uploadUrl, null, contentMd5Base64, RequestBody.INSTANCE.create(uploadFile.getFile(), companion.parse(contentType))).a(), "blockingFirst(...)");
    }

    public final String j(ShareUploadFile uploadFile) {
        String fileName = uploadFile.getFileName();
        if (StringsKt.isBlank(fileName)) {
            fileName = uploadFile.getFile().getName();
        }
        Intrinsics.checkNotNull(fileName);
        return fileName;
    }

    public final String k(String fileName) {
        String strSubstringAfterLast = StringsKt.substringAfterLast(fileName, '.', "");
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strSubstringAfterLast.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim((CharSequence) lowerCase).toString();
    }

    @NotNull
    public final lki<Unit> l(@NotNull final TemplateSharePreSignSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        lki<Unit> lkiVarY = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.jei
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mei.m(session, this);
            }
        }).y(mqh.d());
        Intrinsics.checkNotNullExpressionValue(lkiVarY, "subscribeOn(...)");
        return lkiVarY;
    }

    @NotNull
    public final lki<SharePreSignSession> n(@NotNull final List<ShareUploadFile> files) {
        Intrinsics.checkNotNullParameter(files, "files");
        if (files.isEmpty()) {
            lki<SharePreSignSession> lkiVarM = lki.m(new IllegalArgumentException("upload files empty"));
            Intrinsics.checkNotNullExpressionValue(lkiVarM, "error(...)");
            return lkiVarM;
        }
        lki<SharePreSignSession> lkiVarY = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.kei
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mei.o(this.i, files);
            }
        }).y(mqh.d());
        Intrinsics.checkNotNullExpressionValue(lkiVarY, "subscribeOn(...)");
        return lkiVarY;
    }

    public final SharePreSignSession p(List<ShareUploadFile> files) throws NoSuchAlgorithmException, ShareApiException {
        List<PreSignUploadResp> body;
        Object next;
        ShareUploadFile shareUploadFileF = f(files);
        top topVar = (top) wop.b(top.class);
        String partId = shareUploadFileF.getPartId();
        String strD = d(shareUploadFileF.getFile());
        ResponsesBody<List<PreSignUploadResp>> responsesBodyA = topVar.e(CollectionsKt.listOf(new PreSignUploadReq(4, "archive", shareUploadFileF.getFileName(), Long.valueOf(shareUploadFileF.getFile().length()), "zip", strD, partId, null))).a();
        Intrinsics.checkNotNullExpressionValue(responsesBodyA, "blockingFirst(...)");
        ResponsesBody<List<PreSignUploadResp>> responsesBody = responsesBodyA;
        if (responsesBody.getErrorCode() != 0 || (body = responsesBody.getBody()) == null || body.isEmpty()) {
            String message = responsesBody.getMessage();
            if (message == null) {
                message = "getPreSignUpload failed";
            }
            throw new ShareApiException(message, responsesBody.getErrorCode(), responsesBody.getMessage());
        }
        List<PreSignUploadResp> body2 = responsesBody.getBody();
        Intrinsics.checkNotNull(body2);
        Iterator<T> it = body2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PreSignUploadResp) next).getClientFileId(), partId)) {
                break;
            }
        }
        PreSignUploadResp preSignUploadResp = (PreSignUploadResp) next;
        if (preSignUploadResp == null) {
            List<PreSignUploadResp> body3 = responsesBody.getBody();
            Intrinsics.checkNotNull(body3);
            preSignUploadResp = (PreSignUploadResp) CollectionsKt.first((List) body3);
        }
        String clientFileId = preSignUploadResp.getClientFileId();
        if (clientFileId != null && !StringsKt.isBlank(clientFileId) && !Intrinsics.areEqual(clientFileId, partId)) {
            throw new IllegalStateException("clientFileId mismatch for pre-sign upload");
        }
        Intrinsics.checkNotNull(topVar);
        Intrinsics.checkNotNull(preSignUploadResp);
        i(topVar, preSignUploadResp, strD, shareUploadFileF);
        Long shareId = preSignUploadResp.getShareId();
        if (shareId == null) {
            throw new IllegalStateException("shareId missing after pre-sign upload");
        }
        long jLongValue = shareId.longValue();
        String preUploadId = preSignUploadResp.getPreUploadId();
        return new SharePreSignSession(jLongValue, StringsKt.isBlank(preUploadId) ? null : preUploadId);
    }
}
