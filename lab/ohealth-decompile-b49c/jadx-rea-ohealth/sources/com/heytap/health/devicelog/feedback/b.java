package com.heytap.health.devicelog.feedback;

import android.text.format.Formatter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicelog.feedback.Feedback;
import com.oplus.aiunit.vision.LogGetParam;
import com.oplus.aiunit.vision.LogGetResult;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.xea;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/devicelog/feedback/b;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/f1b;", "Lcom/oplus/aiunit/vision/g1b;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "b", "()Ljava/io/File;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogGetInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogGetInterceptors.kt\ncom/heytap/health/devicelog/feedback/PkgHealthLogFiles\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,437:1\n3829#2:438\n4344#2,2:439\n*S KotlinDebug\n*F\n+ 1 LogGetInterceptors.kt\ncom/heytap/health/devicelog/feedback/PkgHealthLogFiles\n*L\n187#1:438\n187#1:439,2\n*E\n"})
/* loaded from: classes10.dex */
public final class b implements xea<LogGetParam, LogGetResult> {
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    public Object a(@NotNull xea.a<LogGetParam, LogGetResult> aVar, @NotNull Continuation<? super LogGetResult> continuation) {
        Map<String, String> fileKeys;
        File fileB;
        LogGetParam logGetParam = (LogGetParam) aVar.request();
        FeedbackOption fbOption = logGetParam.getFbOption();
        List<String> uploadFailFiles = fbOption.getUploadFailFiles();
        if ((uploadFailFiles != null && !uploadFailFiles.isEmpty()) || ((fileKeys = fbOption.getFileKeys()) != null && !fileKeys.isEmpty())) {
            f2b.o(Feedback.INSTANCE.a(), "PkgHealthLogFiles skip, current is pre commit error now retry");
            return aVar.a(logGetParam, continuation);
        }
        if (fbOption.getCollectLog() && (fileB = b()) != null) {
            Boxing.boxBoolean(logGetParam.f().add(fileB));
        }
        return aVar.a(logGetParam, continuation);
    }

    public final File b() throws Throwable {
        String str;
        List<String> groupValues;
        File fileD = v2b.a.d();
        File[] fileArrListFiles = fileD != null ? fileD.listFiles() : null;
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            f2b.o(Feedback.INSTANCE.a(), "healthLogZip health log file is empty");
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd_HH");
        Regex regex = new Regex("(\\d{4}_\\d{2}_\\d{2}_\\d{2})");
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.endsWith$default(name, ".dog3", false, 2, (Object) null)) {
                try {
                    String name2 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    MatchResult matchResultFind$default = Regex.find$default(regex, name2, 0, 2, null);
                    if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
                        str = "0";
                    }
                    Date date = simpleDateFormat.parse(str);
                    if (TimeUnit.MILLISECONDS.toHours(System.currentTimeMillis() - (date != null ? date.getTime() : 0L)) <= 4) {
                        arrayList.add(file);
                    }
                } catch (Exception e) {
                    f2b.o(Feedback.INSTANCE.a(), "health log zip one file ignore: " + file.getPath() + " ,reason: " + e.getMessage());
                }
            }
        }
        Feedback.Companion companion = Feedback.INSTANCE;
        f2b.c(companion.a(), "toZipLogs:" + arrayList);
        if (arrayList.isEmpty()) {
            f2b.o(companion.a(), "healthLogZip health log file is empty within one days");
            return null;
        }
        File file2 = new File(jf8.a().getCacheDir(), "health_log_" + simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())) + ".zip");
        file2.deleteOnExit();
        file2.createNewFile();
        hp7.z(arrayList, file2.getAbsolutePath());
        f2b.o(companion.a(), "health log zip success, files:" + arrayList.size() + ", size:" + Formatter.formatFileSize(jf8.a(), file2.length()));
        return file2;
    }
}
