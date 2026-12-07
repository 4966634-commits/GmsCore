package com.heytap.health.video.api;

import com.heytap.health.video.model.VideoEditorMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0005\t\n\u000b\f\rB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/video/api/ExportException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ModeMismatch", "NoVideoSource", "NoDepthExportSource", "StaticLayerNotReady", "StaticLayerMp4NotSupported", "Lcom/heytap/health/video/api/ExportException$ModeMismatch;", "Lcom/heytap/health/video/api/ExportException$NoDepthExportSource;", "Lcom/heytap/health/video/api/ExportException$NoVideoSource;", "Lcom/heytap/health/video/api/ExportException$StaticLayerMp4NotSupported;", "Lcom/heytap/health/video/api/ExportException$StaticLayerNotReady;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class ExportException extends Exception {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/video/api/ExportException$ModeMismatch;", "Lcom/heytap/health/video/api/ExportException;", "expected", "Lcom/heytap/health/video/model/VideoEditorMode;", "actual", "<init>", "(Lcom/heytap/health/video/model/VideoEditorMode;Lcom/heytap/health/video/model/VideoEditorMode;)V", "getExpected", "()Lcom/heytap/health/video/model/VideoEditorMode;", "getActual", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ModeMismatch extends ExportException {

        @NotNull
        private final VideoEditorMode actual;

        @NotNull
        private final VideoEditorMode expected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ModeMismatch(@NotNull VideoEditorMode expected, @NotNull VideoEditorMode actual) {
            super("导出需要 " + expected + " 模式，当前为 " + actual, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(expected, "expected");
            Intrinsics.checkNotNullParameter(actual, "actual");
            this.expected = expected;
            this.actual = actual;
        }

        @NotNull
        public final VideoEditorMode getActual() {
            return this.actual;
        }

        @NotNull
        public final VideoEditorMode getExpected() {
            return this.expected;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/video/api/ExportException$NoDepthExportSource;", "Lcom/heytap/health/video/api/ExportException;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoDepthExportSource extends ExportException {
        /* JADX WARN: Multi-variable type inference failed */
        public NoDepthExportSource() {
            super("无可用视频源或静态图层，无法导出序列帧", null, 2, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/video/api/ExportException$NoVideoSource;", "Lcom/heytap/health/video/api/ExportException;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoVideoSource extends ExportException {
        /* JADX WARN: Multi-variable type inference failed */
        public NoVideoSource() {
            super("导出需要已加载的主视频或叠加视频", null, 2, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/video/api/ExportException$StaticLayerMp4NotSupported;", "Lcom/heytap/health/video/api/ExportException;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StaticLayerMp4NotSupported extends ExportException {
        /* JADX WARN: Multi-variable type inference failed */
        public StaticLayerMp4NotSupported() {
            super("仅静态图层时不支持导出视频，请使用 ExportRequest.DepthSplit.Sequence", null, 2, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/video/api/ExportException$StaticLayerNotReady;", "Lcom/heytap/health/video/api/ExportException;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StaticLayerNotReady extends ExportException {
        /* JADX WARN: Multi-variable type inference failed */
        public StaticLayerNotReady() {
            super("静态图层加载中，请稍候再导出", null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ ExportException(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    public /* synthetic */ ExportException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    private ExportException(String str, Throwable th) {
        super(str, th);
    }
}
