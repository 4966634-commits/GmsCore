package com.heytap.facekit.api.logic;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.common.AodMirrorPolicy;
import com.heytap.facekit.api.common.StaticFrameResolver;
import com.heytap.facekit.api.editor.editwidget.DefaultEditWidgetEditor;
import com.heytap.facekit.api.logic.setstyles.EditorOverlayKt;
import com.heytap.facekit.converter.WatchFaceEncoder;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.manifest.ManifestParser;
import com.heytap.facekit.platform.Md5;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.oplus.aiunit.vision.AodMaskGeometry;
import com.oplus.aiunit.vision.EditorSession;
import com.oplus.aiunit.vision.HealthBindingSpec;
import com.oplus.aiunit.vision.StyleSpec;
import com.oplus.aiunit.vision.WatchFaceEditColors;
import com.oplus.aiunit.vision.WatchFaceManifest;
import com.oplus.aiunit.vision.WatchFaceParseResult;
import com.oplus.aiunit.vision.atl;
import com.oplus.aiunit.vision.btl;
import com.oplus.aiunit.vision.esl;
import com.oplus.aiunit.vision.jf0;
import com.oplus.aiunit.vision.mf0;
import com.oplus.aiunit.vision.nae;
import com.oplus.aiunit.vision.r88;
import com.oplus.aiunit.vision.s8b;
import com.oplus.aiunit.vision.ssl;
import com.oplus.aiunit.vision.t2h;
import com.oplus.aiunit.vision.tsl;
import com.oplus.aiunit.vision.ud7;
import com.oplus.aiunit.vision.usl;
import com.oplus.aiunit.vision.ws6;
import com.oplus.aiunit.vision.ysh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0012\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J2\u0010\u001a\u001a\u00020\n\"\u0004\b\u0000\u0010\u00192\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00020\n0\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0013J\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,R/\u00102\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00040-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101RD\u00106\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\n038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00101R/\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u000e0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00101R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010=R\u001a\u0010B\u001a\u00020?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\b9\u0010A\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006C"}, d2 = {"Lcom/heytap/facekit/api/logic/DefaultFaceKitService;", "", "<init>", "()V", "", "directoryPath", "watchfaceName", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/oplus/aiunit/vision/wxo;", "", "callback", "e", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "wristRaiseSwitchPic", "f", "(ZLkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function1;)V", "", "Lcom/oplus/aiunit/vision/ctl;", "styles", "k", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", ExifInterface.GPS_DIRECTION_TRUE, "b", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/ud7;", "log", "j", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/ud7;)V", "Lcom/oplus/aiunit/vision/ssl;", ImageElement.CONTENT_TYPE_NORMAL, CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/ssl;)V", "", "styleIndex", "c", "(Lcom/oplus/aiunit/vision/ssl;ILcom/oplus/aiunit/vision/ud7;)V", "path", "fileName", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/reflect/KFunction1;", "Lkotlin/ParameterName;", "name", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/reflect/KFunction;", "fileReader", "Lkotlin/reflect/KFunction2;", "filePath", "text", "fileWriter", "fileDeleter", "Lcom/oplus/aiunit/vision/ct6;", "d", "Lcom/oplus/aiunit/vision/ct6;", "currentSession", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "sessionProvider", "Lcom/oplus/aiunit/vision/ws6;", "Lcom/oplus/aiunit/vision/ws6;", "()Lcom/oplus/aiunit/vision/ws6;", "editWidget", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultFaceKitService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultFaceKitService.kt\ncom/heytap/facekit/api/logic/DefaultFaceKitService\n+ 2 FaceKitLogScope.kt\ncom/heytap/facekit/platform/FaceKitLogScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ResultHelpers.kt\ncom/heytap/facekit/api/helper/ResultHelpersKt\n+ 5 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 FaceKitLogScope.kt\ncom/heytap/facekit/platform/FaceKitLogScopeKt$loggedResult$1\n*L\n1#1,363:1\n89#2,6:364\n95#2,8:381\n89#2,14:389\n89#2,6:403\n95#2,8:411\n82#2,10:424\n92#2,3:435\n95#2,8:451\n1#3:370\n17#4,5:371\n17#4,5:376\n113#5:409\n113#5:410\n1559#6:419\n1590#6,4:420\n1747#6,2:438\n1747#6,3:440\n1749#6:443\n1864#6,3:444\n1549#6:447\n1620#6,3:448\n1864#6,3:459\n85#7:434\n*S KotlinDebug\n*F\n+ 1 DefaultFaceKitService.kt\ncom/heytap/facekit/api/logic/DefaultFaceKitService\n*L\n69#1:364,6\n69#1:381,8\n117#1:389,14\n138#1:403,6\n138#1:411,8\n192#1:424,10\n192#1:435,3\n192#1:451,8\n80#1:371,5\n87#1:376,5\n148#1:409\n160#1:410\n178#1:419\n178#1:420,4\n207#1:438,2\n208#1:440,3\n207#1:443\n230#1:444,3\n258#1:447\n258#1:448,3\n276#1:459,3\n192#1:434\n*E\n"})
/* loaded from: classes8.dex */
public final class DefaultFaceKitService {

    @Deprecated
    @NotNull
    public static final Json h = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.heytap.facekit.api.logic.DefaultFaceKitService$Companion$saveJson$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setPrettyPrint(true);
            Json.setPrettyPrintIndent("  ");
        }
    }, 1, null);

    @Deprecated
    @NotNull
    public static final Json i = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.heytap.facekit.api.logic.DefaultFaceKitService$Companion$editConfigJson$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setPrettyPrint(true);
            Json.setPrettyPrintIndent("  ");
            Json.setEncodeDefaults(true);
        }
    }, 1, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final KFunction<String> fileReader = DefaultFaceKitService$fileReader$1.INSTANCE;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final KFunction<Unit> fileWriter = DefaultFaceKitService$fileWriter$1.INSTANCE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final KFunction<Boolean> fileDeleter = DefaultFaceKitService$fileDeleter$1.INSTANCE;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public EditorSession currentSession;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<EditorSession> sessionProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ws6 editWidget;

    public DefaultFaceKitService() {
        Function0<EditorSession> function0 = new Function0<EditorSession>() { // from class: com.heytap.facekit.api.logic.DefaultFaceKitService$sessionProvider$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final EditorSession invoke() {
                return this.this$0.currentSession;
            }
        };
        this.sessionProvider = function0;
        this.editWidget = new DefaultEditWidgetEditor(function0);
    }

    public final <T> void b(Function1<? super Result<? extends T>, Unit> callback) {
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("请先 loadWatchFace 创建会话")))));
    }

    public final void c(ssl normal, int styleIndex, ud7 log) {
        for (ysh yshVar : normal.a()) {
            if (yshVar instanceof r88) {
                r88 r88Var = (r88) yshVar;
                if (!r88Var.getAutoSplit() && r88Var.getCompositeFolder().length() == 0) {
                    r88Var.N(r88Var.getFgFolder());
                    log.b("compositeFolder 入参为空，自动以 fgFolder 填充: fgFolder=" + r88Var.getFgFolder() + " styleIndex=" + styleIndex);
                }
            }
        }
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public ws6 getEditWidget() {
        return this.editWidget;
    }

    public void e(@NotNull String directoryPath, @NotNull String watchfaceName, @NotNull Function1<? super Result<WatchFaceParseResult>, Unit> callback) {
        Object objM4889constructorimpl;
        String strTrimEnd;
        Object objM4889constructorimpl2;
        String str;
        Object objM4889constructorimpl3;
        Throwable thM4892exceptionOrNullimpl;
        Object objM4889constructorimpl4;
        WatchFaceEditColors watchFaceEditColors;
        Intrinsics.checkNotNullParameter(directoryPath, "directoryPath");
        Intrinsics.checkNotNullParameter(watchfaceName, "watchfaceName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ud7 ud7Var = new ud7("FaceKitService", "loadWatchFace", "watchfaceName=" + watchfaceName);
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        String str2 = "directoryPath=" + directoryPath;
        ud7Var.a((str2 == null || str2.length() == 0) ? "begin" : "begin " + str2);
        try {
            Result.Companion companion = Result.INSTANCE;
            strTrimEnd = StringsKt.trimEnd(directoryPath, '/', AbstractJsonLexerKt.STRING_ESC);
            String strA = nae.a(strTrimEnd, "manifest.json");
            String strA2 = nae.a(strTrimEnd, "editconfig.json");
            String strG = g(strA, "manifest.json", directoryPath);
            try {
                objM4889constructorimpl2 = Result.m4889constructorimpl((String) ((Function1) this.fileReader).invoke(strA2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                objM4889constructorimpl2 = null;
            }
            str = (String) objM4889constructorimpl2;
            try {
                objM4889constructorimpl3 = Result.m4889constructorimpl(ManifestParser.a.b(strG));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl3);
        } catch (Throwable th3) {
            try {
                Result.Companion companion4 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th4));
            }
        }
        if (thM4892exceptionOrNullimpl != null) {
            String message = thM4892exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = Reflection.getOrCreateKotlinClass(thM4892exceptionOrNullimpl.getClass()).getSimpleName();
            }
            throw new IllegalStateException("解析 manifest.json 失败 (directoryPath=" + directoryPath + "): " + message, thM4892exceptionOrNullimpl);
        }
        WatchFaceManifest watchFaceManifest = (WatchFaceManifest) objM4889constructorimpl3;
        if (str == null) {
            ud7Var.a("editconfig.json 缺失或不可读，使用空 WatchFaceEditColors");
            watchFaceEditColors = new WatchFaceEditColors((List) null, 0, (String) null, 7, (DefaultConstructorMarker) null);
        } else {
            try {
                objM4889constructorimpl4 = Result.m4889constructorimpl(ManifestParser.a.a(str));
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.INSTANCE;
                objM4889constructorimpl4 = Result.m4889constructorimpl(ResultKt.createFailure(th5));
            }
            Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl4);
            if (thM4892exceptionOrNullimpl2 != null) {
                String message2 = thM4892exceptionOrNullimpl2.getMessage();
                if (message2 == null) {
                    message2 = Reflection.getOrCreateKotlinClass(thM4892exceptionOrNullimpl2.getClass()).getSimpleName();
                }
                throw new IllegalStateException("解析 editconfig.json 失败 (directoryPath=" + directoryPath + "): " + message2, thM4892exceptionOrNullimpl2);
            }
            watchFaceEditColors = (WatchFaceEditColors) objM4889constructorimpl4;
        }
        WatchFaceEditColors watchFaceEditColors2 = watchFaceEditColors;
        WatchFaceManifest watchFaceManifestA = s8b.a(watchFaceManifest, Md5.a.a(watchfaceName));
        ssl sslVarA = tsl.a(watchFaceManifestA.i().get(0));
        int size = watchFaceManifestA.i().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(null);
        }
        this.currentSession = new EditorSession(strTrimEnd, watchFaceManifestA, sslVarA, watchFaceEditColors2, arrayList, (Function1) this.fileDeleter);
        j(watchFaceManifestA, ud7Var);
        ud7Var.a("session ready facekit.version=6.10.5 rootPath=" + strTrimEnd + " uuid=" + watchFaceManifestA.getUuid());
        objM4889constructorimpl = Result.m4889constructorimpl(new WatchFaceParseResult(watchFaceManifestA, watchFaceEditColors2));
        Throwable thM4892exceptionOrNullimpl3 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl3 == null) {
            ud7Var.a("end ok cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms");
        } else {
            ud7Var.c("end failed cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms", thM4892exceptionOrNullimpl3);
        }
        callback.invoke(Result.m4888boximpl(objM4889constructorimpl));
    }

    public void f(boolean wristRaiseSwitchPic, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(callback, "callback");
        EditorSession editorSession = this.currentSession;
        if (editorSession == null) {
            t2h.a(callback);
            return;
        }
        ud7 ud7Var = new ud7("FaceKitService", "packWatchFace", "uuid=" + editorSession.getManifest().getUuid());
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        String str2 = "rootPath=" + editorSession.getRootPath() + " wristRaiseSwitchPic=" + wristRaiseSwitchPic;
        if (str2 == null || str2.length() == 0) {
            str = "begin";
        } else {
            str = "begin " + str2;
        }
        ud7Var.a(str);
        try {
            Result.Companion companion = Result.INSTANCE;
            WatchFaceEncoder.a.d(editorSession.getManifest(), editorSession.getEditColors(), editorSession.getRootPath(), null, wristRaiseSwitchPic, editorSession.e());
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            ud7Var.a("end ok cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms");
        } else {
            ud7Var.c("end failed cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms", thM4892exceptionOrNullimpl);
        }
        callback.invoke(Result.m4888boximpl(objM4889constructorimpl));
    }

    public final String g(String path, String fileName, String directoryPath) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((String) ((Function1) this.fileReader).invoke(path));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return (String) objM4889constructorimpl;
        }
        String message = thM4892exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = Reflection.getOrCreateKotlinClass(thM4892exceptionOrNullimpl.getClass()).getSimpleName();
        }
        throw new IllegalStateException("读取 " + fileName + " 失败 (path=" + path + ", directoryPath=" + directoryPath + "): " + message, thM4892exceptionOrNullimpl);
    }

    public final void h(ssl normal) {
        for (ysh yshVar : normal.a()) {
            if (yshVar instanceof r88) {
                r88 r88Var = (r88) yshVar;
                if (r88Var.getFgFolder().length() == 0) {
                    throw new IllegalArgumentException("fs 元素必填 fgFolder");
                }
                if (r88Var.getAutoSplit() && r88Var.getCompositeFolder().length() == 0) {
                    throw new IllegalArgumentException("fs 元素 autoSplit=true 必填 compositeFolder");
                }
            }
        }
    }

    public void i(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Object objM4889constructorimpl;
        String rootPath;
        String strA;
        Object objM4889constructorimpl2;
        Throwable thM4892exceptionOrNullimpl;
        Object objM4889constructorimpl3;
        Intrinsics.checkNotNullParameter(callback, "callback");
        EditorSession editorSession = this.currentSession;
        if (editorSession == null) {
            t2h.a(callback);
            return;
        }
        ud7 ud7Var = new ud7("FaceKitService", "save", "uuid=" + editorSession.getManifest().getUuid());
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        String str2 = "rootPath=" + editorSession.getRootPath();
        if (str2 == null || str2.length() == 0) {
            str = "begin";
        } else {
            str = "begin " + str2;
        }
        ud7Var.a(str);
        try {
            Result.Companion companion = Result.INSTANCE;
            rootPath = editorSession.getRootPath();
            strA = nae.a(rootPath, "editconfig.json");
            Json json = i;
            WatchFaceEditColors editColors = editorSession.getEditColors();
            json.getSerializersModule();
            try {
                ((Function2) this.fileWriter).invoke(strA, json.encodeToString(WatchFaceEditColors.INSTANCE.serializer(), editColors));
                objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
        } catch (Throwable th2) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
            }
        }
        if (thM4892exceptionOrNullimpl != null) {
            String message = thM4892exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = Reflection.getOrCreateKotlinClass(thM4892exceptionOrNullimpl.getClass()).getSimpleName();
            }
            throw new IllegalStateException("保存 editconfig.json 失败 (path=" + strA + ", rootPath=" + rootPath + "): " + message, thM4892exceptionOrNullimpl);
        }
        String strA2 = nae.a(rootPath, "manifest.json");
        Json json2 = h;
        WatchFaceManifest manifest = editorSession.getManifest();
        json2.getSerializersModule();
        try {
            ((Function2) this.fileWriter).invoke(strA2, json2.encodeToString(WatchFaceManifest.INSTANCE.serializer(), manifest));
            objM4889constructorimpl3 = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.INSTANCE;
            objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl3);
        if (thM4892exceptionOrNullimpl2 != null) {
            String message2 = thM4892exceptionOrNullimpl2.getMessage();
            if (message2 == null) {
                message2 = Reflection.getOrCreateKotlinClass(thM4892exceptionOrNullimpl2.getClass()).getSimpleName();
            }
            throw new IllegalStateException("保存 manifest.json 失败 (path=" + strA2 + ", rootPath=" + rootPath + "): " + message2, thM4892exceptionOrNullimpl2);
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        Throwable thM4892exceptionOrNullimpl3 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl3 == null) {
            ud7Var.a("end ok cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms");
        } else {
            ud7Var.c("end failed cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms", thM4892exceptionOrNullimpl3);
        }
        callback.invoke(Result.m4888boximpl(objM4889constructorimpl));
    }

    public final void j(WatchFaceManifest manifest, ud7 log) {
        int i2 = 0;
        for (Object obj : manifest.h()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(usl.a.a((ssl) obj, i2));
            if (thM4892exceptionOrNullimpl != null) {
                ud7.d(log, "manifest 违反 invariant (AOD): " + thM4892exceptionOrNullimpl.getMessage() + "; 加载允许但后续写入将拒绝", null, 2, null);
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(@NotNull List<StyleSpec> styles, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        long j;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EditorSession editorSession = this.currentSession;
        if (editorSession == null) {
            b(callback);
            return;
        }
        ud7 ud7Var = new ud7("FaceKitService", "setStyles", "uuid=" + editorSession.getManifest().getUuid() + " stylesSize=" + styles.size());
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        ud7Var.a("begin");
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
            } catch (Throwable th) {
                th = th;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                callback.invoke(Result.m4888boximpl(objM4889constructorimpl));
            }
        } catch (Throwable th3) {
            th = th3;
            j = jM6325markNowz9LOYto;
        }
        if (styles.isEmpty()) {
            throw new IllegalArgumentException("styles 不能为空");
        }
        WatchFaceManifest manifest = editorSession.getManifest();
        ssl sslVar = (ssl) CollectionsKt.firstOrNull((List) manifest.i());
        int maxStyleCount = DeviceProfile.INSTANCE.a(manifest.getWatchName()).getMaxStyleCount();
        if (styles.size() > maxStyleCount) {
            throw new IllegalStateException("样式数已达上限 " + maxStyleCount);
        }
        List<StyleSpec> list = styles;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<btl> listB = ((StyleSpec) it.next()).b();
                if (!(listB instanceof Collection) || !listB.isEmpty()) {
                    for (btl btlVar : listB) {
                        if (!(btlVar instanceof btl.DataLinkageSequenceFrameRes) && !(btlVar instanceof btl.DataLinkageImageRes)) {
                            HealthBindingSpec health = null;
                            btl.FsRes fsRes = btlVar instanceof btl.FsRes ? (btl.FsRes) btlVar : null;
                            if ((fsRes != null ? fsRes.getHealth() : null) == null) {
                                btl.VjaRes vjaRes = btlVar instanceof btl.VjaRes ? (btl.VjaRes) btlVar : null;
                                if ((vjaRes != null ? vjaRes.getHealth() : null) == null) {
                                    btl.PdaRes pdaRes = btlVar instanceof btl.PdaRes ? (btl.PdaRes) btlVar : null;
                                    if (pdaRes != null) {
                                        health = pdaRes.getHealth();
                                    }
                                    if (health != null) {
                                    }
                                }
                            }
                        }
                        if (styles.size() != 1) {
                            throw new IllegalArgumentException("健康数据绑定不支持多样式");
                        }
                    }
                }
            }
        }
        WatchFaceEditColors editColors = editorSession.getEditColors();
        ArrayList arrayList = new ArrayList(styles.size());
        ArrayList arrayList2 = new ArrayList(styles.size());
        StaticFrameResolver staticFrameResolverD = jf0.a.d(editorSession.getRootPath());
        AodMaskGeometry aodMaskGeometryC = mf0.a.c(manifest);
        try {
            int i2 = 0;
            for (Object obj : styles) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                WatchFaceManifest watchFaceManifest = manifest;
                long j2 = jM6325markNowz9LOYto;
                try {
                    ssl sslVarA = atl.a(editorSession.getRootPath(), editorSession.getTemplateSkeleton(), (StyleSpec) obj);
                    h(sslVarA);
                    if (i2 == 0) {
                        EditorOverlayKt.a(sslVarA, sslVar);
                    }
                    int i4 = i2;
                    ssl sslVarE = AodMirrorPolicy.a.e(sslVarA, staticFrameResolverD, editorSession.getRootPath(), aodMaskGeometryC.getWidth(), aodMaskGeometryC.getHeight());
                    ResultKt.throwOnFailure(usl.a.a(sslVarE, i4));
                    c(sslVarA, i4, ud7Var);
                    arrayList.add(sslVarA);
                    arrayList2.add(sslVarE);
                    i2 = i3;
                    manifest = watchFaceManifest;
                    jM6325markNowz9LOYto = j2;
                } catch (Exception e) {
                    e = e;
                    editorSession.f(editColors);
                    throw e;
                }
            }
            WatchFaceManifest watchFaceManifest2 = manifest;
            j = jM6325markNowz9LOYto;
            watchFaceManifest2.i().clear();
            watchFaceManifest2.i().addAll(arrayList);
            watchFaceManifest2.h().clear();
            watchFaceManifest2.h().addAll(arrayList2);
            List<StyleSpec> list2 = styles;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((StyleSpec) it2.next()).getWidgetCustomColor());
            }
            editorSession.g(arrayList3);
            esl.a.h(editorSession.getRootPath(), styles, ud7Var);
            ud7Var.a("setStyles 完成 count=" + arrayList.size());
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                ud7Var.a("end ok cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(j)) + "ms");
            } else {
                ud7Var.c("end failed cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(j)) + "ms", thM4892exceptionOrNullimpl);
            }
            callback.invoke(Result.m4888boximpl(objM4889constructorimpl));
        } catch (Exception e2) {
            e = e2;
        }
    }
}
