package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.xgo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 Ô\u00012\u00020\u0001:\u0002Ô\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\n\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001aJ\u0019\u0010 \u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010\u001aJ\u000f\u0010#\u001a\u00020\u001eH&¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020%H¦@¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001eH&¢\u0006\u0004\b)\u0010$J\u000f\u0010*\u001a\u00020\u001eH&¢\u0006\u0004\b*\u0010$J\u000f\u0010+\u001a\u00020\u001eH&¢\u0006\u0004\b+\u0010$J\u000f\u0010,\u001a\u00020\u001eH&¢\u0006\u0004\b,\u0010$J5\u00101\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00102\u001c\u00100\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040/\u0012\u0006\u0012\u0004\u0018\u00010\u00010.H&¢\u0006\u0004\b1\u00102J'\u00108\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u001e2\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00042\u0006\u00104\u001a\u000203H&¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u001e2\b\b\u0002\u0010<\u001a\u00020\u001eH&¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0004H&¢\u0006\u0004\b?\u0010\u001aJ!\u0010@\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\b\b\u0002\u00107\u001a\u000206H&¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00042\u0006\u00104\u001a\u000203H&¢\u0006\u0004\bB\u0010;J\u001f\u0010D\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\u0006\u0010C\u001a\u000206H&¢\u0006\u0004\bD\u0010AJ\u0017\u0010E\u001a\u00020\u00042\u0006\u00104\u001a\u000203H&¢\u0006\u0004\bE\u0010;J'\u0010H\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\u0006\u0010C\u001a\u0002062\u0006\u0010G\u001a\u00020FH&¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00042\u0006\u00104\u001a\u000203H&¢\u0006\u0004\bJ\u0010;J\u0019\u0010K\u001a\u0004\u0018\u00010F2\u0006\u00104\u001a\u000203H&¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u001e2\u0006\u00104\u001a\u000203H&¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0004H&¢\u0006\u0004\bO\u0010\u001aJ\u000f\u0010P\u001a\u00020\u0004H&¢\u0006\u0004\bP\u0010\u001aJ\u000f\u0010Q\u001a\u00020\u001eH&¢\u0006\u0004\bQ\u0010$J\u000f\u0010R\u001a\u00020\u001eH&¢\u0006\u0004\bR\u0010$J\u000f\u0010S\u001a\u00020\u001eH&¢\u0006\u0004\bS\u0010$J\u0017\u0010T\u001a\u00020\u001e2\u0006\u00104\u001a\u000203H&¢\u0006\u0004\bT\u0010NJ\u000f\u0010U\u001a\u00020\u001eH&¢\u0006\u0004\bU\u0010$J\u000f\u0010V\u001a\u00020\u001eH&¢\u0006\u0004\bV\u0010$J\u000f\u0010W\u001a\u00020\u001eH&¢\u0006\u0004\bW\u0010$J\u000f\u0010X\u001a\u00020\u001eH&¢\u0006\u0004\bX\u0010$J\u000f\u0010Y\u001a\u00020\u0004H&¢\u0006\u0004\bY\u0010\u001aJ\u000f\u0010Z\u001a\u00020\u0004H&¢\u0006\u0004\bZ\u0010\u001aJ\u000f\u0010[\u001a\u00020\u0004H&¢\u0006\u0004\b[\u0010\u001aJ\u000f\u0010\\\u001a\u00020\u0004H&¢\u0006\u0004\b\\\u0010\u001aJ\u000f\u0010]\u001a\u00020\u001eH&¢\u0006\u0004\b]\u0010$J\u0017\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u001eH&¢\u0006\u0004\b_\u0010!J\u000f\u0010`\u001a\u00020\u0010H&¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u0010H&¢\u0006\u0004\bb\u0010cJ#\u0010f\u001a\u00020\u00042\b\b\u0002\u0010d\u001a\u00020\u001e2\b\b\u0002\u0010e\u001a\u00020\u001eH&¢\u0006\u0004\bf\u0010>J\u001a\u0010g\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020%H¦@¢\u0006\u0004\bg\u0010(J\u000f\u0010h\u001a\u00020\u0004H&¢\u0006\u0004\bh\u0010\u001aJ\u001a\u0010i\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020%H¦@¢\u0006\u0004\bi\u0010(Jl\u0010v\u001a\u0004\u0018\u00010F2\u0006\u0010k\u001a\u00020j2\u0006\u0010m\u001a\u00020l2\b\u0010n\u001a\u0004\u0018\u00010l2\u0006\u0010o\u001a\u00020F2\u0006\u0010p\u001a\u00020\u001e2\b\u0010q\u001a\u0004\u0018\u00010F2\u0006\u0010r\u001a\u00020\u00102\u0006\u0010s\u001a\u00020\u00102\b\u0010t\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010lH¦@¢\u0006\u0004\bv\u0010wJ2\u0010z\u001a\u00020\u00042\u0006\u0010m\u001a\u00020l2\b\u0010n\u001a\u0004\u0018\u00010l2\u0006\u0010x\u001a\u00020\u00102\u0006\u0010y\u001a\u00020\u0010H¦@¢\u0006\u0004\bz\u0010{J<\u0010|\u001a\u0004\u0018\u00010F2\u0006\u0010k\u001a\u00020j2\u0006\u0010r\u001a\u00020\u00102\u0006\u0010s\u001a\u00020\u00102\u0006\u0010o\u001a\u00020F2\b\u0010t\u001a\u0004\u0018\u00010FH¦@¢\u0006\u0004\b|\u0010}J5\u0010\u0080\u0001\u001a\u00020\u00042\u0006\u0010k\u001a\u00020j2\u0006\u0010r\u001a\u00020\u00102\u0006\u0010s\u001a\u00020\u00102\b\u0010\u007f\u001a\u0004\u0018\u00010~H¦@¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001Je\u0010\u008a\u0001\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020F2\u0007\u0010\u0082\u0001\u001a\u00020F2\u0007\u0010\u0083\u0001\u001a\u00020\u001e2\u0007\u0010\u0084\u0001\u001a\u00020\u00102\u0007\u0010\u0085\u0001\u001a\u00020\u001e2\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u001e2\n\b\u0002\u0010\u0088\u0001\u001a\u00030\u0087\u00012\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H¦@¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0013\u0010\u008c\u0001\u001a\u00020\u0004H¦@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0013\u0010\u008e\u0001\u001a\u00020\u0004H¦@¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u008f\u0001\u0010\u001aJ\u001a\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0090\u0001H¦@¢\u0006\u0006\b\u0091\u0001\u0010\u008d\u0001J\u0011\u0010\u0092\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u0092\u0001\u0010\u001aJ\u0011\u0010\u0093\u0001\u001a\u00020\u001eH&¢\u0006\u0005\b\u0093\u0001\u0010$J\u001c\u0010\u0095\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u0094\u0001\u001a\u00020\u001eH&¢\u0006\u0005\b\u0095\u0001\u0010!J\u0011\u0010\u0096\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u0096\u0001\u0010\u001aJ\u0013\u0010\u0097\u0001\u001a\u00020\u0004H¦@¢\u0006\u0006\b\u0097\u0001\u0010\u008d\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u0098\u0001\u0010\u001aJ\u0013\u0010\u0099\u0001\u001a\u00020\u0004H¦@¢\u0006\u0006\b\u0099\u0001\u0010\u008d\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u009a\u0001\u0010\u001aJ\u0011\u0010\u009b\u0001\u001a\u00020\u001eH&¢\u0006\u0005\b\u009b\u0001\u0010$J\u0011\u0010\u009c\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u009c\u0001\u0010\u001aJ\u0011\u0010\u009d\u0001\u001a\u00020\u001eH&¢\u0006\u0005\b\u009d\u0001\u0010$J\u001d\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010\u0016\u001a\u00030\u009e\u0001H¦@¢\u0006\u0006\b \u0001\u0010¡\u0001J$\u0010¤\u0001\u001a\u00020\u001e2\u0007\u0010¢\u0001\u001a\u00020\u001e2\u0007\u0010£\u0001\u001a\u00020\u001eH&¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0011\u0010¦\u0001\u001a\u00020\u001eH&¢\u0006\u0005\b¦\u0001\u0010$J\u001b\u0010¨\u0001\u001a\u00020\u001e2\u0007\u0010§\u0001\u001a\u00020\u001eH&¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001c\u0010«\u0001\u001a\u00020\u00042\u0007\u0010ª\u0001\u001a\u00020~H¦@¢\u0006\u0006\b«\u0001\u0010¬\u0001J%\u0010¯\u0001\u001a\u00020\u00042\u0007\u0010\u00ad\u0001\u001a\u00020\u001e2\u0007\u0010®\u0001\u001a\u00020~H¦@¢\u0006\u0006\b¯\u0001\u0010°\u0001J&\u0010±\u0001\u001a\u00020\u001e2\u0007\u0010\u00ad\u0001\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020%H¦@¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0011\u0010³\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b³\u0001\u0010\u001aJ6\u0010¸\u0001\u001a\u00020\u00042\t\u0010´\u0001\u001a\u0004\u0018\u00010l2\t\u0010µ\u0001\u001a\u0004\u0018\u00010l2\f\b\u0002\u0010·\u0001\u001a\u0005\u0018\u00010¶\u0001H&¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001c\u0010¼\u0001\u001a\u00020\u00042\b\u0010»\u0001\u001a\u00030º\u0001H&¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b¾\u0001\u0010\u001aJ%\u0010Á\u0001\u001a\u00020\u00042\u0007\u0010¿\u0001\u001a\u00020\u00102\u0007\u0010À\u0001\u001a\u00020\u0010H¦@¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J&\u0010Å\u0001\u001a\u00020\u00042\u0007\u0010Ã\u0001\u001a\u00020\u001e2\t\u0010Ä\u0001\u001a\u0004\u0018\u00010FH&¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001a\u0010Ç\u0001\u001a\u00020\u00042\u0007\u0010Ã\u0001\u001a\u00020\u001eH&¢\u0006\u0005\bÇ\u0001\u0010!J&\u0010Ë\u0001\u001a\u00020\u00042\b\u0010É\u0001\u001a\u00030È\u00012\b\u0010Ê\u0001\u001a\u00030È\u0001H&¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001c\u0010Î\u0001\u001a\u00020\u00042\b\u0010Í\u0001\u001a\u00030È\u0001H&¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0012\u0010Ð\u0001\u001a\u00020~H&¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u0011\u0010Ò\u0001\u001a\u00020\u0004H&¢\u0006\u0005\bÒ\u0001\u0010\u001aJ\u0011\u0010Ó\u0001\u001a\u00020\u0004H&¢\u0006\u0005\bÓ\u0001\u0010\u001aJ\u0011\u0010Ô\u0001\u001a\u00020\u0004H&¢\u0006\u0005\bÔ\u0001\u0010\u001aJ$\u0010×\u0001\u001a\u00020%2\u0007\u0010\u0016\u001a\u00030Õ\u00012\u0007\u0010Ö\u0001\u001a\u00020\u0010H&¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u001b\u0010Ú\u0001\u001a\u00020\u00042\u0007\u0010Ù\u0001\u001a\u00020%H&¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u001b\u0010Ü\u0001\u001a\u00020\u00042\u0007\u0010Ù\u0001\u001a\u00020%H&¢\u0006\u0006\bÜ\u0001\u0010Û\u0001J\u0019\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020%0Ý\u0001H&¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J$\u0010â\u0001\u001a\u00020\u001e2\u0007\u0010à\u0001\u001a\u00020\u00102\u0007\u0010á\u0001\u001a\u00020\u0010H&¢\u0006\u0006\bâ\u0001\u0010ã\u0001J$\u0010å\u0001\u001a\u00020\u001e2\u0007\u0010Ù\u0001\u001a\u00020%2\u0007\u0010\u0016\u001a\u00030ä\u0001H&¢\u0006\u0006\bå\u0001\u0010æ\u0001J-\u0010é\u0001\u001a\u00020\u001e2\u0007\u0010ç\u0001\u001a\u00020\u00102\u0007\u0010\u0016\u001a\u00030è\u00012\u0007\u0010Ö\u0001\u001a\u00020\u0010H&¢\u0006\u0006\bé\u0001\u0010ê\u0001J$\u0010ì\u0001\u001a\u00020\u00042\u0007\u0010ë\u0001\u001a\u00020F2\u0007\u0010Ù\u0001\u001a\u00020%H&¢\u0006\u0006\bì\u0001\u0010í\u0001J\u001b\u0010î\u0001\u001a\u00020\u00042\u0007\u0010Ù\u0001\u001a\u00020%H&¢\u0006\u0006\bî\u0001\u0010Û\u0001J\u001b\u0010ï\u0001\u001a\u00020\u00042\u0007\u0010Ù\u0001\u001a\u00020%H&¢\u0006\u0006\bï\u0001\u0010Û\u0001J\u001b\u0010ð\u0001\u001a\u00020\u00042\u0007\u0010Ù\u0001\u001a\u00020%H&¢\u0006\u0006\bð\u0001\u0010Û\u0001J\u001b\u0010ñ\u0001\u001a\u00020\u00042\u0007\u0010Ù\u0001\u001a\u00020%H&¢\u0006\u0006\bñ\u0001\u0010Û\u0001J\u001a\u0010ó\u0001\u001a\u00020\u00042\u0007\u0010ò\u0001\u001a\u00020\u001eH&¢\u0006\u0005\bó\u0001\u0010!J\u001e\u0010ô\u0001\u001a\u00020\u00042\n\b\u0002\u0010\u0088\u0001\u001a\u00030\u0087\u0001H&¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u0011\u0010ö\u0001\u001a\u00020\u0004H&¢\u0006\u0005\bö\u0001\u0010\u001aJ\u0011\u0010÷\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b÷\u0001\u0010\u001aJ<\u0010ý\u0001\u001a\u00020\u00042\b\u0010ù\u0001\u001a\u00030ø\u00012\u0007\u0010Ö\u0001\u001a\u00020\u00102\n\b\u0002\u0010û\u0001\u001a\u00030ú\u00012\t\b\u0002\u0010ü\u0001\u001a\u00020\u0010H&¢\u0006\u0006\bý\u0001\u0010þ\u0001J<\u0010ÿ\u0001\u001a\u00020\u00042\b\u0010ù\u0001\u001a\u00030ø\u00012\u0007\u0010Ö\u0001\u001a\u00020\u00102\n\b\u0002\u0010û\u0001\u001a\u00030ú\u00012\t\b\u0002\u0010ü\u0001\u001a\u00020\u0010H&¢\u0006\u0006\bÿ\u0001\u0010þ\u0001J\u0011\u0010\u0080\u0002\u001a\u00020\u0004H&¢\u0006\u0005\b\u0080\u0002\u0010\u001aJ\u0013\u0010\u0082\u0002\u001a\u00030\u0081\u0002H&¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u001a\u0010\u0084\u0002\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H¦@¢\u0006\u0005\b\u0084\u0002\u0010(J'\u0010\u0087\u0002\u001a\u00020\u00042\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010F2\b\u0010\u0086\u0002\u001a\u00030\u0085\u0002H&¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002¨\u0006\u0089\u0002À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;", "callbacks", "", "p1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;)V", "Lkotlin/Function0;", "onReady", "onDestroyed", "k", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", "B0", "(Landroid/view/ViewGroup;)V", "", "widthPx", "heightPx", "a0", "(II)V", "Lcom/oplus/aiunit/vision/hpe;", "spec", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "y0", "()V", "d", "b", "c", "", "releaseGpu", "J0", "(Z)V", "release", "f", "()Z", "", "timeoutMs", "h0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "G0", "l1", "C", "generation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "g0", "(ILkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "shouldPlay", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "trackMode", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "n0", "(Lcom/oplus/aiunit/vision/azm;)V", "suppressResumeCompose", ExifInterface.LONGITUDE_WEST, "(ZZ)V", UserInfo.SEX_FEMALE, "I0", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "I", "mode", "r", ExifInterface.GPS_DIRECTION_TRUE, "", "reason", "a1", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;Ljava/lang/String;)V", "U", "U0", "(Lcom/oplus/aiunit/vision/azm;)Ljava/lang/String;", "o0", "(Lcom/oplus/aiunit/vision/azm;)Z", "D0", "N0", ExifInterface.LONGITUDE_EAST, "g1", "R", "Q0", "K0", "n", "v", "i1", "h1", "w0", "s0", "R0", "z0", "inProgress", "W0", "Y0", "()I", "X", "(I)Z", "requireRingBeforePresent", "requireOverlayBeforePresent", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "D", "P", "y", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "windowRestoreKey", "dofOnly", "cutoutColorHex", "hostWidth", "hostHeight", "windowAlreadyRestoredForKey", "backgroundPlate", "C0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenWidth", "screenHeight", "A0", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ic4;", "fallbackRegion", "E0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageId", "timeBpReady", "topOverlayCount", "stickerPresent", "preserveMultiSlotOverlays", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "refreshPlan", "applyOverlays", "H0", "(Ljava/lang/String;Ljava/lang/String;ZIZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/h;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "w", "Lkotlin/Result;", "o", "z", "t", "deferStaticOverlays", CmcdData.STREAMING_FORMAT_SS, "M", "G", "q", "H", "J", UserInfo.SEX_OTHER, "o1", "u", "Lcom/oplus/aiunit/vision/r98;", "Lcom/oplus/aiunit/vision/q98;", "e", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "depthEffectEnabled", "outlineEffectEnabled", "B", "(ZZ)Z", "N", "requirePortraitForVideo", "d0", "(Z)Z", "region", "Z", "(Lcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isVideoSlot", TypedValues.AttributesType.S_TARGET, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ZLcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S", "(ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O0", "backgroundMask", "foregroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "n1", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;)V", "Lcom/oplus/aiunit/vision/rxe;", "policy", "Q", "(Lcom/oplus/aiunit/vision/rxe;)V", "p0", "contentWidthPx", "contentHeightPx", TtmlNode.TAG_P, "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enabled", "colorHex", "e0", "(ZLjava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "", "dxNormalized", "dyNormalized", "b0", "(FF)V", "factor", "f0", "(F)V", "x", "()Lcom/oplus/aiunit/vision/ic4;", "play", "pause", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/dzd;", "previewHostWidthPx", "c1", "(Lcom/oplus/aiunit/vision/dzd;I)J", "overlayId", "i0", "(J)V", "d1", "", "u0", "()Ljava/util/List;", "digitsZ", "backgroundZ", "Y", "(II)Z", "Lcom/oplus/aiunit/vision/dzd$c;", "x0", "(JLcom/oplus/aiunit/vision/dzd$c;)Z", "index", "Lcom/oplus/aiunit/vision/dzd$b;", "r0", "(ILcom/oplus/aiunit/vision/dzd$b;I)Z", "refreshKey", "q0", "(Ljava/lang/String;J)V", "f1", "e1", "k0", "l0", "revealed", "m0", "k1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "Z0", "P0", "Landroid/view/View;", "view", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "layerZ", "S0", "(Landroid/view/View;ILcom/heytap/health/video/api/DepthOverlayExportTrack;I)V", "c0", "j0", "Lcom/oplus/aiunit/vision/xgo;", "m1", "()Lcom/oplus/aiunit/vision/xgo;", "X0", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;", "scene", "v0", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewProfile;", "profile", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewProfile;Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        @NotNull
        public final a a(@NotNull Context context, @NotNull TemplatePreviewProfile profile, @NotNull CoroutineScope scope) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(profile, "profile");
            Intrinsics.checkNotNullParameter(scope, "scope");
            return new TemplateDepthPreviewSessionImpl(context, profile, scope);
        }
    }

    static /* synthetic */ Object F0(a aVar, boolean z, long j, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitReadyForCropApply");
        }
        if ((i & 2) != 0) {
            j = 2500;
        }
        return aVar.S(z, j, continuation);
    }

    static /* synthetic */ void L0(a aVar, Bitmap bitmap, Bitmap bitmap2, RingPreviewParams ringPreviewParams, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applySlotMasks");
        }
        if ((i & 4) != 0) {
            ringPreviewParams = null;
        }
        aVar.n1(bitmap, bitmap2, ringPreviewParams);
    }

    static /* synthetic */ void M0(a aVar, VpOverlayRefreshPlan vpOverlayRefreshPlan, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeChromeOverlaysOnly");
        }
        if ((i & 1) != 0) {
            vpOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        }
        aVar.k1(vpOverlayRefreshPlan);
    }

    static /* synthetic */ Object T0(a aVar, long j, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitOverlayPreviewReady");
        }
        if ((i & 1) != 0) {
            j = 2500;
        }
        return aVar.y(j, continuation);
    }

    static /* synthetic */ Object V0(a aVar, String str, String str2, boolean z, int i, boolean z2, boolean z3, VpOverlayRefreshPlan vpOverlayRefreshPlan, Function0 function0, Continuation continuation, int i2, Object obj) {
        if (obj == null) {
            return aVar.H0(str, str2, z, i, z2, (i2 & 32) != 0 ? false : z3, (i2 & 64) != 0 ? VpOverlayRefreshPlan.INSTANCE.a() : vpOverlayRefreshPlan, function0, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reapplyPreviewOverlays");
    }

    static /* synthetic */ Object b1(a aVar, long j, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitRingPreviewReady");
        }
        if ((i & 1) != 0) {
            j = 2500;
        }
        return aVar.D(j, continuation);
    }

    static /* synthetic */ void j1(a aVar, View view, int i, DepthOverlayExportTrack depthOverlayExportTrack, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshTimeOverlayRaster");
        }
        aVar.S0(view, i, (i3 & 4) != 0 ? DepthOverlayExportTrack.PREVIEW_ONLY : depthOverlayExportTrack, (i3 & 8) != 0 ? jym.a.H0(PackLayerComponentId.TIME_DIGITS, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, null, false, false, false, false, null, null, false, 255, null)).getLayerZ() : i2);
    }

    @Nullable
    Object A(boolean z, @NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object A0(@NotNull Bitmap bitmap, @Nullable Bitmap bitmap2, int i, int i2, @NotNull Continuation<? super Unit> continuation);

    boolean B(boolean depthEffectEnabled, boolean outlineEffectEnabled);

    void B0(@NotNull ViewGroup parent);

    boolean C();

    @Nullable
    Object C0(@NotNull TemplateImageItem templateImageItem, @NotNull Bitmap bitmap, @Nullable Bitmap bitmap2, @NotNull String str, boolean z, @Nullable String str2, int i, int i2, @Nullable String str3, @Nullable Bitmap bitmap3, @NotNull Continuation<? super String> continuation);

    @Nullable
    Object D(long j, @NotNull Continuation<? super Boolean> continuation);

    void D0();

    boolean E();

    @Nullable
    Object E0(@NotNull TemplateImageItem templateImageItem, int i, int i2, @Nullable ic4 ic4Var, @NotNull Continuation<? super Unit> continuation);

    void F();

    @Nullable
    Object G(@NotNull Continuation<? super Unit> continuation);

    boolean G0();

    @Nullable
    Object H(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object H0(@NotNull String str, @NotNull String str2, boolean z, int i, boolean z2, boolean z3, @NotNull VpOverlayRefreshPlan vpOverlayRefreshPlan, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Boolean> continuation);

    void I(@NotNull TemplatePreviewFrame frame);

    void I0(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode trackMode);

    void J();

    void J0(boolean releaseGpu);

    @Nullable
    Object K(@NotNull Continuation<? super Unit> continuation);

    boolean K0();

    @Nullable
    Object L(@NotNull Continuation<? super Unit> continuation);

    void M();

    boolean N();

    void N0();

    boolean O();

    void O0();

    void P();

    void P0();

    void Q(@NotNull PreviewWindowPolicy policy);

    boolean Q0(@NotNull TemplatePreviewFrame frame);

    boolean R();

    void R0();

    @Nullable
    Object S(boolean z, long j, @NotNull Continuation<? super Boolean> continuation);

    void S0(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ);

    void T(@NotNull TemplatePreviewFrame frame);

    void U(@NotNull TemplatePreviewFrame frame);

    @Nullable
    String U0(@NotNull TemplatePreviewFrame frame);

    void V(boolean requireRingBeforePresent, boolean requireOverlayBeforePresent);

    void W(boolean shouldPlay, boolean suppressResumeCompose);

    void W0(boolean inProgress);

    boolean X(int generation);

    @Nullable
    Object X0(long j, @NotNull Continuation<? super Boolean> continuation);

    boolean Y(int digitsZ, int backgroundZ);

    int Y0();

    @Nullable
    Object Z(@NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation);

    void Z0();

    void a();

    void a0(int widthPx, int heightPx);

    void a1(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode, @NotNull String reason);

    void b();

    void b0(float dxNormalized, float dyNormalized);

    void c();

    void c0(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ);

    long c1(@NotNull dzd spec, int previewHostWidthPx);

    void d();

    boolean d0(boolean requirePortraitForVideo);

    void d1(long overlayId);

    @Nullable
    Object e(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation);

    void e0(boolean enabled, @Nullable String colorHex);

    void e1(long overlayId);

    boolean f();

    void f0(float factor);

    void f1(long overlayId);

    void g0(int generation, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block);

    boolean g1();

    @Nullable
    Object h0(long j, @NotNull Continuation<? super Boolean> continuation);

    void h1();

    boolean i();

    void i0(long overlayId);

    boolean i1();

    void j0();

    void k(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed);

    void k0(long overlayId);

    void k1(@NotNull VpOverlayRefreshPlan refreshPlan);

    void l(boolean enabled);

    void l0(long overlayId);

    boolean l1();

    void m(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode);

    void m0(boolean revealed);

    @NotNull
    xgo m1();

    boolean n();

    void n0(@NotNull TemplatePreviewFrame frame);

    void n1(@Nullable Bitmap backgroundMask, @Nullable Bitmap foregroundMask, @Nullable RingPreviewParams ringPreviewParams);

    @Nullable
    Object o(@NotNull Continuation<? super Result<Unit>> continuation);

    boolean o0(@NotNull TemplatePreviewFrame frame);

    void o1();

    @Nullable
    Object p(int i, int i2, @NotNull Continuation<? super Unit> continuation);

    void p0();

    void p1(@NotNull i callbacks);

    void pause();

    void play();

    void q();

    void q0(@NotNull String refreshKey, long overlayId);

    void r(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode);

    boolean r0(int index, @NotNull dzd.Image spec, int previewHostWidthPx);

    void release();

    void s(boolean deferStaticOverlays);

    void s0();

    void setPresentationShape(@NotNull PlayerPresentationShapeSpec spec);

    boolean t();

    @Nullable
    Object t0(@NotNull TemplateImageItem templateImageItem, int i, int i2, @NotNull String str, @Nullable String str2, @NotNull Continuation<? super String> continuation);

    boolean u();

    @NotNull
    List<Long> u0();

    boolean v();

    void v0(@Nullable String pageId, @NotNull TemplatePreviewScene scene);

    void w();

    void w0();

    @NotNull
    ic4 x();

    boolean x0(long overlayId, @NotNull dzd.MaskedSlotVideo spec);

    @Nullable
    Object y(long j, @NotNull Continuation<? super Boolean> continuation);

    void y0();

    void z();

    boolean z0();
}
