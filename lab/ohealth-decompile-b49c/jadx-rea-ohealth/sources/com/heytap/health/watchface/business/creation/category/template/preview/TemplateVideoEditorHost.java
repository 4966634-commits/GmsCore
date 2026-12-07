package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoEditorHost;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpOverlayRefreshPlan;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.dm5;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.rio;
import com.oplus.aiunit.vision.tm5;
import com.oplus.aiunit.vision.xgo;
import com.oplus.aiunit.vision.zgo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\n\b\u0007\u0018\u0000 X2\u00020\u0001:\u0002Ú\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0014¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u000bJ\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020*¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u0010)J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010)J\u0015\u00106\u001a\u00020\t2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J-\u0010;\u001a\u00020\t2\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u0001082\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u000108¢\u0006\u0004\b;\u0010<J\u001d\u0010@\u001a\u00020\t2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=¢\u0006\u0004\b@\u0010AJ \u0010D\u001a\u00020\t2\u0006\u0010B\u001a\u00020=2\u0006\u0010C\u001a\u00020=H\u0086@¢\u0006\u0004\bD\u0010EJ\u008e\u0001\u0010S\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010H\u001a\u0004\u0018\u00010F2\u0006\u0010I\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u00142\b\u0010K\u001a\u0004\u0018\u00010\u00112\u0006\u0010L\u001a\u00020\u00142\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\t082\u001c\u0010P\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0O\u0012\u0006\u0012\u0004\u0018\u00010\u00010N2\u000e\b\u0002\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u0014082\n\b\u0002\u0010R\u001a\u0004\u0018\u00010FH\u0086@¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\t¢\u0006\u0004\bU\u0010\u000bJ\"\u0010X\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u00142\b\b\u0002\u0010W\u001a\u00020\fH\u0086@¢\u0006\u0004\bX\u0010YJ \u0010\\\u001a\u00020\t2\u0006\u0010V\u001a\u00020\u00142\u0006\u0010[\u001a\u00020ZH\u0086@¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020\t¢\u0006\u0004\b^\u0010\u000bJ!\u0010a\u001a\u00020\t2\b\b\u0002\u0010_\u001a\u00020\u00142\b\b\u0002\u0010`\u001a\u00020\u0014¢\u0006\u0004\ba\u0010bJ\u001a\u0010c\u001a\u00020\u00142\b\b\u0002\u0010W\u001a\u00020\fH\u0086@¢\u0006\u0004\bc\u0010dJ\r\u0010e\u001a\u00020\t¢\u0006\u0004\be\u0010\u000bJ\u001a\u0010f\u001a\u00020\u00142\b\b\u0002\u0010W\u001a\u00020\fH\u0086@¢\u0006\u0004\bf\u0010dJ\r\u0010g\u001a\u00020\u0014¢\u0006\u0004\bg\u0010)J\r\u0010h\u001a\u00020\u0014¢\u0006\u0004\bh\u0010)J\u001a\u0010i\u001a\u00020\u00142\b\b\u0002\u0010W\u001a\u00020\fH\u0080@¢\u0006\u0004\bi\u0010dJ-\u0010n\u001a\u00020\t2\b\u0010j\u001a\u0004\u0018\u00010F2\b\u0010k\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010l¢\u0006\u0004\bn\u0010oJ\u0015\u0010r\u001a\u00020\t2\u0006\u0010q\u001a\u00020p¢\u0006\u0004\br\u0010sJ\u0015\u0010t\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0014¢\u0006\u0004\bt\u0010&J\u001f\u0010v\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00142\b\u0010u\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bv\u0010wJ1\u0010~\u001a\u00020\f2\u0006\u0010y\u001a\u00020x2\u0006\u0010z\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020{2\b\b\u0002\u0010}\u001a\u00020=¢\u0006\u0004\b~\u0010\u007fJ4\u0010\u0080\u0001\u001a\u00020\t2\u0006\u0010y\u001a\u00020x2\u0006\u0010z\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020{2\b\b\u0002\u0010}\u001a\u00020=¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J3\u0010\u0082\u0001\u001a\u00020\f2\u0006\u0010y\u001a\u00020x2\u0006\u0010z\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020{2\b\b\u0002\u0010}\u001a\u00020=¢\u0006\u0005\b\u0082\u0001\u0010\u007fJ4\u0010\u0083\u0001\u001a\u00020\t2\u0006\u0010y\u001a\u00020x2\u0006\u0010z\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020{2\b\b\u0002\u0010}\u001a\u00020=¢\u0006\u0006\b\u0083\u0001\u0010\u0081\u0001J\"\u0010\u0086\u0001\u001a\u00020\u00142\u0007\u0010\u0084\u0001\u001a\u00020=2\u0007\u0010\u0085\u0001\u001a\u00020=¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J!\u0010\u0089\u0001\u001a\u00020\f2\u0007\u0010!\u001a\u00030\u0088\u00012\u0006\u0010z\u001a\u00020=¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0017\u0010\u008b\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u008b\u0001\u0010\u000fJ\u0017\u0010\u008c\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u008c\u0001\u0010\u000fJ\u0017\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\f0\u008d\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J!\u0010\u0091\u0001\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0007\u0010!\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J*\u0010\u0095\u0001\u001a\u00020\u00142\u0007\u0010\u0093\u0001\u001a\u00020=2\u0007\u0010!\u001a\u00030\u0094\u00012\u0006\u0010z\u001a\u00020=¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J!\u0010\u0098\u0001\u001a\u00020\t2\u0007\u0010\u0097\u0001\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0017\u0010\u009a\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u009a\u0001\u0010\u000fJ\u0017\u0010\u009b\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u009b\u0001\u0010\u000fJ\u0017\u0010\u009c\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u009c\u0001\u0010\u000fJ\u0017\u0010\u009d\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u009d\u0001\u0010\u000fJ\u000f\u0010\u009e\u0001\u001a\u00020\t¢\u0006\u0005\b\u009e\u0001\u0010\u000bJ\u000f\u0010\u009f\u0001\u001a\u00020\t¢\u0006\u0005\b\u009f\u0001\u0010\u000bJ\u0017\u0010 \u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b \u0001\u0010\u000fJ\u0018\u0010¢\u0001\u001a\u00020\t2\u0007\u0010¡\u0001\u001a\u00020\u0014¢\u0006\u0005\b¢\u0001\u0010&J\u000f\u0010£\u0001\u001a\u00020\t¢\u0006\u0005\b£\u0001\u0010\u000bJ\u000f\u0010¤\u0001\u001a\u00020\t¢\u0006\u0005\b¤\u0001\u0010\u000bJ\u001c\u0010§\u0001\u001a\u00020\t2\n\b\u0002\u0010¦\u0001\u001a\u00030¥\u0001¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u000f\u0010©\u0001\u001a\u00020\t¢\u0006\u0005\b©\u0001\u0010\u000bJ\"\u0010«\u0001\u001a\u00020\t2\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\t08H\u0086@¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0013\u0010\u00ad\u0001\u001a\u00020\tH\u0086@¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0013\u0010¯\u0001\u001a\u00020\tH\u0086@¢\u0006\u0006\b¯\u0001\u0010®\u0001J\u000f\u0010°\u0001\u001a\u00020\t¢\u0006\u0005\b°\u0001\u0010\u000bJ\u001a\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00020\t0±\u0001H\u0086@¢\u0006\u0006\b²\u0001\u0010®\u0001J\u000f\u0010³\u0001\u001a\u00020\t¢\u0006\u0005\b³\u0001\u0010\u000bJ\u000f\u0010´\u0001\u001a\u00020\u0014¢\u0006\u0005\b´\u0001\u0010)J\u001a\u0010¶\u0001\u001a\u00020\t2\t\b\u0002\u0010µ\u0001\u001a\u00020\u0014¢\u0006\u0005\b¶\u0001\u0010&J\u000f\u0010·\u0001\u001a\u00020\t¢\u0006\u0005\b·\u0001\u0010\u000bJ\u0013\u0010¸\u0001\u001a\u00020\tH\u0086@¢\u0006\u0006\b¸\u0001\u0010®\u0001J\u000f\u0010¹\u0001\u001a\u00020\t¢\u0006\u0005\b¹\u0001\u0010\u000bJ\u0013\u0010º\u0001\u001a\u00020\tH\u0086@¢\u0006\u0006\bº\u0001\u0010®\u0001J\u000f\u0010»\u0001\u001a\u00020\t¢\u0006\u0005\b»\u0001\u0010\u000bJ\u000f\u0010¼\u0001\u001a\u00020\u0014¢\u0006\u0005\b¼\u0001\u0010)J\u000f\u0010½\u0001\u001a\u00020\u0014¢\u0006\u0005\b½\u0001\u0010)Jd\u0010Â\u0001\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0007\u0010¾\u0001\u001a\u00020\u00142\u0007\u0010¿\u0001\u001a\u00020=2\u0007\u0010À\u0001\u001a\u00020\u00142\t\b\u0002\u0010Á\u0001\u001a\u00020\u00142\n\b\u0002\u0010¦\u0001\u001a\u00030¥\u00012\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\t08H\u0086@¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u000f\u0010Ä\u0001\u001a\u00020\u0014¢\u0006\u0005\bÄ\u0001\u0010)J\u000f\u0010Å\u0001\u001a\u00020\u0014¢\u0006\u0005\bÅ\u0001\u0010)J\u0019\u0010Ç\u0001\u001a\u00020\u00142\u0007\u0010Æ\u0001\u001a\u00020\u0014¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001d\u0010Ë\u0001\u001a\u00030Ê\u00012\u0007\u0010!\u001a\u00030É\u0001H\u0086@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0010\u0010Í\u0001\u001a\u00020Z¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001b\u0010Ï\u0001\u001a\u00020\t2\u0006\u0010[\u001a\u00020ZH\u0086@¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u000f\u0010Ñ\u0001\u001a\u00020\t¢\u0006\u0005\bÑ\u0001\u0010\u000bJ\u000f\u0010Ò\u0001\u001a\u00020\t¢\u0006\u0005\bÒ\u0001\u0010\u000bJ\u000f\u0010Ó\u0001\u001a\u00020\t¢\u0006\u0005\bÓ\u0001\u0010\u000bJ\u000f\u0010Ô\u0001\u001a\u00020\t¢\u0006\u0005\bÔ\u0001\u0010\u000bJ\u000f\u0010Õ\u0001\u001a\u00020\t¢\u0006\u0005\bÕ\u0001\u0010\u000bJ\u0018\u0010×\u0001\u001a\u00020\t2\u0007\u0010Ö\u0001\u001a\u00020\u0014¢\u0006\u0005\b×\u0001\u0010&J\u000f\u0010Ø\u0001\u001a\u00020\t¢\u0006\u0005\bØ\u0001\u0010\u000bJ\u000f\u0010Ù\u0001\u001a\u00020\t¢\u0006\u0005\bÙ\u0001\u0010\u000bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001b\u0010à\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010ß\u0001R\u0018\u0010á\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b³\u0001\u0010\u001dR\u0018\u0010ã\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bâ\u0001\u0010\u001dR\u001e\u0010ç\u0001\u001a\t\u0012\u0004\u0012\u00020\f0ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R5\u0010ì\u0001\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0è\u0001j\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f`é\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0018\u0010î\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bí\u0001\u0010\u001dR\u0018\u0010ï\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u001dR\u001e\u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020\f0ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010æ\u0001R\u0018\u0010ñ\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bË\u0001\u0010\u001dR\u001d\u0010ô\u0001\u001a\t\u0012\u0004\u0012\u00020\f0ò\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010ó\u0001R\u0018\u0010õ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010\u008e\u0001R \u0010÷\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bS\u0010ö\u0001R \u0010ø\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010ö\u0001R\u0017\u0010ù\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010\u0017R\u0018\u0010ú\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bº\u0001\u0010\u0017R\u0018\u0010û\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u008e\u0001¨\u0006ü\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoEditorHost;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/tm5;", "H", "()Lcom/oplus/aiunit/vision/tm5;", "", "N", "()V", "", "overlayId", CmcdData.STREAM_TYPE_LIVE, "(J)V", "A0", "", "pageId", "reason", "", UserInfo.SEX_FEMALE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "depthEffectEnabled", "outlineEffectEnabled", "X", "(ZZ)Z", "Lcom/oplus/aiunit/vision/xgo;", "J", "()Lcom/oplus/aiunit/vision/xgo;", "K", "Lcom/oplus/aiunit/vision/hpe;", "spec", "J0", "(Lcom/oplus/aiunit/vision/hpe;)V", "enabled", "I0", "(Z)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "S", "()Z", "", "dxNormalized", "dyNormalized", "e0", "(FF)V", "factor", "H0", "(F)V", "U", "Y", "Landroid/view/ViewGroup;", "parent", "o", "(Landroid/view/ViewGroup;)V", "Lkotlin/Function0;", "onReady", "onDestroyed", "L0", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "widthPx", "heightPx", "U0", "(II)V", "contentWidthPx", "contentHeightPx", "h0", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "dofOnly", "cutoutEnabled", "cutoutColorHex", "depthEnabled", "applySlotMasks", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "onRestoreWindow", "isCancelled", "backgroundPlate", "n", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "isVideoSlot", "timeoutMs", CmcdData.STREAMING_FORMAT_SS, "(ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ic4;", "region", "j0", "(ZLcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F0", "requireRingBeforePresent", "requireOverlayBeforePresent", "i0", "(ZZ)V", "t", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ExifInterface.LONGITUDE_EAST, TtmlNode.TAG_P, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "r", "backgroundMask", "foregroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;)V", "Lcom/oplus/aiunit/vision/rxe;", "policy", "M0", "(Lcom/oplus/aiunit/vision/rxe;)V", "N0", "colorHex", "P0", "(ZLjava/lang/String;)V", "Landroid/view/View;", "view", "previewHostWidthPx", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "layerZ", "x", "(Landroid/view/View;ILcom/heytap/health/video/api/DepthOverlayExportTrack;I)J", "m0", "(Landroid/view/View;ILcom/heytap/health/video/api/DepthOverlayExportTrack;I)V", "w", "l0", "digitsZ", "backgroundZ", "V0", "(II)Z", "Lcom/oplus/aiunit/vision/dzd;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/dzd;I)J", "q0", "B0", "", "Z", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/dzd$c;", "T0", "(JLcom/oplus/aiunit/vision/dzd$c;)Z", "index", "Lcom/oplus/aiunit/vision/dzd$b;", "D0", "(ILcom/oplus/aiunit/vision/dzd$b;I)Z", "refreshKey", "t0", "(Ljava/lang/String;J)V", "s0", "o0", "r0", "n0", "v0", "C0", "p0", "revealed", "K0", "w0", "z0", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "refreshPlan", "x0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "B", "applyOverlays", "R0", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S0", "v", "Lkotlin/Result;", "G", "d", ExifInterface.GPS_DIRECTION_TRUE, "deferStaticOverlays", "u", "O0", "g0", "D", "q", "c", "Q", "M", "timeBpReady", "topOverlayCount", "stickerPresent", "preserveMultiSlotOverlays", "k0", "(Ljava/lang/String;Ljava/lang/String;ZIZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/h;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "R", "requirePortraitForVideo", "y", "(Z)Z", "Lcom/oplus/aiunit/vision/r98;", "Lcom/oplus/aiunit/vision/q98;", "k", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "()Lcom/oplus/aiunit/vision/ic4;", "j", "(Lcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f0", "E0", "c0", "a0", "b0", "releaseGpu", "d0", "G0", "u0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/oplus/aiunit/vision/tm5;", "depthPreview", "Landroid/view/ViewGroup;", "attachedParent", "timeOverlayId", "e", "timeBgOverlayId", "", "f", "Ljava/util/List;", "multiSlotOverlayIds", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "g", "Ljava/util/LinkedHashMap;", "topOverlayIds", CmcdData.STREAMING_FORMAT_HLS, "stickerOverlayId", "borderOverlayId", "shadeOverlayIds", "blackPlateOverlayId", "", "Ljava/util/Set;", "gatedOverlayIds", "previewOverlaysRevealed", "Lkotlin/jvm/functions/Function0;", "surfaceOnReady", "surfaceOnDestroyed", "surfaceReadyEventCount", "surfaceDestroyedEventCount", "suppressSurfaceDestroyCallbacks", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoEditorHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoEditorHost.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoEditorHost\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,904:1\n1#2:905\n254#3:906\n1869#4,2:907\n1869#4,2:909\n1869#4,2:911\n1869#4,2:913\n1869#4,2:915\n*S KotlinDebug\n*F\n+ 1 TemplateVideoEditorHost.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoEditorHost\n*L\n469#1:906\n596#1:907,2\n622#1:909,2\n656#1:911,2\n663#1:913,2\n695#1:915,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoEditorHost {
    public static final int t = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public tm5 depthPreview;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public ViewGroup attachedParent;

    /* renamed from: d, reason: from kotlin metadata */
    public long timeOverlayId;

    /* renamed from: e, reason: from kotlin metadata */
    public long timeBgOverlayId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<Long> multiSlotOverlayIds;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, Long> topOverlayIds;

    /* renamed from: h, reason: from kotlin metadata */
    public long stickerOverlayId;

    /* renamed from: i, reason: from kotlin metadata */
    public long borderOverlayId;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<Long> shadeOverlayIds;

    /* renamed from: k, reason: from kotlin metadata */
    public long blackPlateOverlayId;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<Long> gatedOverlayIds;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean previewOverlaysRevealed;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> surfaceOnReady;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> surfaceOnDestroyed;

    /* renamed from: p, reason: from kotlin metadata */
    public volatile int surfaceReadyEventCount;

    /* renamed from: q, reason: from kotlin metadata */
    public volatile int surfaceDestroyedEventCount;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean suppressSurfaceDestroyCallbacks;

    public TemplateVideoEditorHost(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.depthPreview = H();
        this.timeOverlayId = -1L;
        this.timeBgOverlayId = -1L;
        this.multiSlotOverlayIds = new ArrayList();
        this.topOverlayIds = new LinkedHashMap<>();
        this.stickerOverlayId = -1L;
        this.borderOverlayId = -1L;
        this.shadeOverlayIds = new ArrayList();
        this.blackPlateOverlayId = -1L;
        this.gatedOverlayIds = new LinkedHashSet();
        this.previewOverlaysRevealed = true;
    }

    public static final Unit O(TemplateVideoEditorHost templateVideoEditorHost) {
        templateVideoEditorHost.surfaceReadyEventCount++;
        Function0<Unit> function0 = templateVideoEditorHost.surfaceOnReady;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit P(TemplateVideoEditorHost templateVideoEditorHost) {
        Function0<Unit> function0;
        templateVideoEditorHost.surfaceDestroyedEventCount++;
        if (!templateVideoEditorHost.suppressSurfaceDestroyCallbacks && (function0 = templateVideoEditorHost.surfaceOnDestroyed) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void y0(TemplateVideoEditorHost templateVideoEditorHost, VpOverlayRefreshPlan vpOverlayRefreshPlan, int i, Object obj) {
        if ((i & 1) != 0) {
            vpOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        }
        templateVideoEditorHost.x0(vpOverlayRefreshPlan);
    }

    public final void A() {
        B();
        J().A();
    }

    public final void A0() {
        xgo xgoVarJ = J();
        Iterator<T> it = this.multiSlotOverlayIds.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue >= 0) {
                xgoVarJ.z(jLongValue);
            }
        }
        this.multiSlotOverlayIds.clear();
    }

    public final void B() {
        this.multiSlotOverlayIds.clear();
        this.topOverlayIds.clear();
        this.stickerOverlayId = -1L;
        this.borderOverlayId = -1L;
        this.shadeOverlayIds.clear();
        this.blackPlateOverlayId = -1L;
        this.gatedOverlayIds.clear();
        G0();
    }

    public final void B0(long overlayId) {
        if (overlayId < 0) {
            return;
        }
        J().z(overlayId);
        this.multiSlotOverlayIds.remove(Long.valueOf(overlayId));
        this.gatedOverlayIds.remove(Long.valueOf(overlayId));
    }

    public final void C() {
        tm5.V(this.depthPreview, null, 0.0f, 2, null);
    }

    public final void C0() {
        xgo xgoVarJ = J();
        Iterator<T> it = this.shadeOverlayIds.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue >= 0) {
                xgoVarJ.z(jLongValue);
            }
        }
        this.shadeOverlayIds.clear();
    }

    public final void D() {
        this.depthPreview.q();
    }

    public final boolean D0(int index, @NotNull dzd.Image spec, int previewHostWidthPx) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (index < 0 || index >= this.multiSlotOverlayIds.size()) {
            return false;
        }
        long jLongValue = this.multiSlotOverlayIds.get(index).longValue();
        if (jLongValue >= 0) {
            J().z(jLongValue);
        }
        long jI = i(spec, previewHostWidthPx);
        if (jI < 0) {
            return false;
        }
        this.multiSlotOverlayIds.set(index, Long.valueOf(jI));
        E0();
        return true;
    }

    public final void E() {
        this.depthPreview.getEditor().P();
    }

    public final void E0() {
        this.depthPreview.getEditor().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(String str, String str2, Continuation<? super Boolean> continuation) throws Throwable {
        TemplateVideoEditorHost$commitOwnPresentationMutation$1 templateVideoEditorHost$commitOwnPresentationMutation$1;
        Object objG;
        if (continuation instanceof TemplateVideoEditorHost$commitOwnPresentationMutation$1) {
            templateVideoEditorHost$commitOwnPresentationMutation$1 = (TemplateVideoEditorHost$commitOwnPresentationMutation$1) continuation;
            int i = templateVideoEditorHost$commitOwnPresentationMutation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVideoEditorHost$commitOwnPresentationMutation$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVideoEditorHost$commitOwnPresentationMutation$1 = new TemplateVideoEditorHost$commitOwnPresentationMutation$1(this, continuation);
            }
        }
        Object obj = templateVideoEditorHost$commitOwnPresentationMutation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVideoEditorHost$commitOwnPresentationMutation$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            templateVideoEditorHost$commitOwnPresentationMutation$1.L$0 = str;
            templateVideoEditorHost$commitOwnPresentationMutation$1.L$1 = str2;
            templateVideoEditorHost$commitOwnPresentationMutation$1.label = 1;
            objG = G(templateVideoEditorHost$commitOwnPresentationMutation$1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) templateVideoEditorHost$commitOwnPresentationMutation$1.L$1;
            str = (String) templateVideoEditorHost$commitOwnPresentationMutation$1.L$0;
            ResultKt.throwOnFailure(obj);
            objG = ((Result) obj).getValue();
        }
        if (Result.m4896isSuccessimpl(objG)) {
            return Boxing.boxBoolean(true);
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objG);
        if (T()) {
            d();
            if ((thM4892exceptionOrNullimpl instanceof CancellationException) || thM4892exceptionOrNullimpl != null) {
                throw thM4892exceptionOrNullimpl;
            }
            throw new IllegalStateException("presentationMutation commit failed");
        }
        if (thM4892exceptionOrNullimpl instanceof CancellationException) {
            throw thM4892exceptionOrNullimpl;
        }
        hnp.b("TemplateVideoEditorHost", "reapplyPreviewOverlays commit aborted page=" + str + " reason=" + str2 + ": " + (thM4892exceptionOrNullimpl != null ? thM4892exceptionOrNullimpl.getMessage() : null));
        return Boxing.boxBoolean(false);
    }

    public final void F0() {
        this.depthPreview.getEditor().g0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(@NotNull Continuation<? super Result<Unit>> continuation) {
        TemplateVideoEditorHost$commitPresentationMutation$1 templateVideoEditorHost$commitPresentationMutation$1;
        if (continuation instanceof TemplateVideoEditorHost$commitPresentationMutation$1) {
            templateVideoEditorHost$commitPresentationMutation$1 = (TemplateVideoEditorHost$commitPresentationMutation$1) continuation;
            int i = templateVideoEditorHost$commitPresentationMutation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVideoEditorHost$commitPresentationMutation$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVideoEditorHost$commitPresentationMutation$1 = new TemplateVideoEditorHost$commitPresentationMutation$1(this, continuation);
            }
        }
        Object obj = templateVideoEditorHost$commitPresentationMutation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVideoEditorHost$commitPresentationMutation$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        tm5 tm5Var = this.depthPreview;
        templateVideoEditorHost$commitPresentationMutation$1.label = 1;
        Object objO = tm5Var.o(templateVideoEditorHost$commitPresentationMutation$1);
        return objO == coroutine_suspended ? coroutine_suspended : objO;
    }

    public final void G0() {
        this.timeOverlayId = -1L;
        this.timeBgOverlayId = -1L;
    }

    public final tm5 H() {
        return rio.a.a(this.context);
    }

    public final void H0(float factor) {
        this.depthPreview.Q(factor);
    }

    @NotNull
    /* renamed from: I, reason: from getter */
    public final tm5 getDepthPreview() {
        return this.depthPreview;
    }

    public final void I0(boolean enabled) {
        J().v0(enabled);
    }

    @NotNull
    public final xgo J() {
        return this.depthPreview.getEditor();
    }

    public final void J0(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        J().setPresentationShape(spec);
    }

    @NotNull
    public final xgo K() {
        return this.depthPreview.getEditor();
    }

    public final void K0(boolean revealed) {
        if (this.previewOverlaysRevealed == revealed) {
            return;
        }
        this.previewOverlaysRevealed = revealed;
        Iterator<T> it = this.gatedOverlayIds.iterator();
        while (it.hasNext()) {
            l(((Number) it.next()).longValue());
        }
    }

    public final boolean L() {
        return this.depthPreview.T();
    }

    public final void L0(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed) {
        this.surfaceOnReady = onReady;
        this.surfaceOnDestroyed = onDestroyed;
        N();
    }

    public final boolean M() {
        return this.depthPreview.u();
    }

    public final void M0(@NotNull PreviewWindowPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        J().Q(policy);
    }

    public final void N() {
        this.depthPreview.k(new Function0() { // from class: com.oplus.aiunit.vision.h3n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateVideoEditorHost.O(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.i3n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateVideoEditorHost.P(this.i);
            }
        });
    }

    public final void N0(boolean enabled) {
        this.depthPreview.R(enabled);
    }

    public final void O0() {
        this.depthPreview.M();
    }

    public final void P0(boolean enabled, @Nullable String colorHex) {
        xgo editor = this.depthPreview.getEditor();
        editor.i0(enabled);
        if (colorHex != null) {
            if (StringsKt.isBlank(colorHex)) {
                colorHex = null;
            }
            if (colorHex != null) {
                editor.H(colorHex);
            }
        }
    }

    public final boolean Q() {
        return this.depthPreview.O();
    }

    @Nullable
    public final Object Q0(@NotNull Continuation<? super Unit> continuation) {
        Object objK = this.depthPreview.K(continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public final boolean R() {
        return this.depthPreview.F();
    }

    @Nullable
    public final Object R0(@NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        function0.invoke();
        Object objK = this.depthPreview.K(continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public final boolean S() {
        return this.depthPreview.C();
    }

    @Nullable
    public final Object S0(@NotNull Continuation<? super Unit> continuation) {
        Object objL = this.depthPreview.L(continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }

    public final boolean T() {
        return this.depthPreview.t();
    }

    public final boolean T0(long overlayId, @NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return dm5.a.b(J(), overlayId, spec, this.context);
    }

    public final boolean U() {
        return this.attachedParent != null;
    }

    public final void U0(int widthPx, int heightPx) {
        if (widthPx <= 0 || heightPx <= 0) {
            return;
        }
        hnp.a("TemplateVideoEditorHost", "updatePreviewSize: " + widthPx + "x" + heightPx);
        this.depthPreview.j(widthPx, heightPx);
    }

    public final boolean V() {
        return this.depthPreview.f();
    }

    public final boolean V0(int digitsZ, int backgroundZ) {
        xgo xgoVarJ = J();
        long j = this.timeOverlayId;
        boolean z = j >= 0 && zgo.u0(xgoVarJ, j, Integer.valueOf(digitsZ), null, null, null, 28, null);
        long j2 = this.timeBgOverlayId;
        return z || ((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) >= 0 && zgo.u0(xgoVarJ, j2, Integer.valueOf(backgroundZ), null, null, null, 28, null));
    }

    public final boolean W() {
        return this.depthPreview.i();
    }

    public final boolean X(boolean depthEffectEnabled, boolean outlineEffectEnabled) {
        return this.depthPreview.getEditor().B(depthEffectEnabled, outlineEffectEnabled);
    }

    /* renamed from: Y, reason: from getter */
    public final boolean getSuppressSurfaceDestroyCallbacks() {
        return this.suppressSurfaceDestroyCallbacks;
    }

    @NotNull
    public final List<Long> Z() {
        return CollectionsKt.toList(this.multiSlotOverlayIds);
    }

    public final void a0() {
        this.depthPreview.v();
    }

    public final void b0() {
        this.depthPreview.getEditor().c();
    }

    public final void c() {
        this.depthPreview.J();
    }

    public final void c0() {
        this.depthPreview.getEditor().d();
    }

    public final void d() {
        this.depthPreview.z();
    }

    public final void d0(boolean releaseGpu) {
        this.depthPreview.U(releaseGpu);
    }

    public final void e0(float dxNormalized, float dyNormalized) {
        this.depthPreview.D(dxNormalized, dyNormalized);
    }

    public final void f0() {
        this.depthPreview.play();
    }

    @Nullable
    public final Object g0(@NotNull Continuation<? super Unit> continuation) {
        Object objG = this.depthPreview.G(continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Nullable
    public final Object h0(int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        Object objP = this.depthPreview.p(i, i2, continuation);
        return objP == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP : Unit.INSTANCE;
    }

    public final long i(@NotNull dzd spec, int previewHostWidthPx) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return J().f0(this.context, spec, RangesKt.coerceAtLeast(previewHostWidthPx, 1));
    }

    public final void i0(boolean requireRingBeforePresent, boolean requireOverlayBeforePresent) {
        if (W()) {
            this.depthPreview.getEditor().r0(requireRingBeforePresent, requireOverlayBeforePresent);
        }
    }

    @Nullable
    public final Object j(@NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        Object objI = this.depthPreview.I(ic4Var, continuation);
        return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
    }

    @Nullable
    public final Object j0(boolean z, @NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        Object objA = this.depthPreview.A(z, ic4Var, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Nullable
    public final Object k(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation) {
        return this.depthPreview.e(fusedStageApplySpec, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #1 {all -> 0x0048, blocks: (B:13:0x0043, B:47:0x00e8, B:49:0x00f0, B:20:0x006f, B:43:0x00c1), top: B:63:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoEditorHost] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [int] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k0(@NotNull String str, @NotNull String str2, boolean z, int i, boolean z2, boolean z3, @NotNull VpOverlayRefreshPlan vpOverlayRefreshPlan, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        TemplateVideoEditorHost$reapplyPreviewOverlays$1 templateVideoEditorHost$reapplyPreviewOverlays$1;
        String str3;
        String str4;
        boolean z4;
        VpOverlayRefreshPlan vpOverlayRefreshPlan2;
        boolean z5;
        boolean z6;
        String str5;
        if (continuation instanceof TemplateVideoEditorHost$reapplyPreviewOverlays$1) {
            templateVideoEditorHost$reapplyPreviewOverlays$1 = (TemplateVideoEditorHost$reapplyPreviewOverlays$1) continuation;
            int i2 = templateVideoEditorHost$reapplyPreviewOverlays$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateVideoEditorHost$reapplyPreviewOverlays$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateVideoEditorHost$reapplyPreviewOverlays$1 = new TemplateVideoEditorHost$reapplyPreviewOverlays$1(this, continuation);
            }
        }
        Object objF = templateVideoEditorHost$reapplyPreviewOverlays$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateVideoEditorHost$reapplyPreviewOverlays$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objF);
                int i4 = (T() || Q()) ? 0 : 1;
                if (i4 != 0) {
                    v();
                }
                if (z3) {
                    x0(vpOverlayRefreshPlan);
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$0 = str;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$1 = str2;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$2 = vpOverlayRefreshPlan;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$3 = SpillingKt.nullOutSpilledVariable(function0);
                    templateVideoEditorHost$reapplyPreviewOverlays$1.Z$0 = z;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.I$0 = i;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.Z$1 = z2;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.Z$2 = z3;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.I$1 = i4;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.label = 1;
                    if (R0(function0, templateVideoEditorHost$reapplyPreviewOverlays$1) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                try {
                    if (vpOverlayRefreshPlan.n()) {
                        z0();
                        templateVideoEditorHost$reapplyPreviewOverlays$1.L$0 = str;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.L$1 = str2;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.L$2 = vpOverlayRefreshPlan;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.L$3 = SpillingKt.nullOutSpilledVariable(function0);
                        templateVideoEditorHost$reapplyPreviewOverlays$1.Z$0 = z;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.I$0 = i;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.Z$1 = z2;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.Z$2 = z3;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.I$1 = i4;
                        templateVideoEditorHost$reapplyPreviewOverlays$1.label = 1;
                        if (R0(function0, templateVideoEditorHost$reapplyPreviewOverlays$1) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    x0(vpOverlayRefreshPlan);
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$0 = str;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$1 = str2;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$2 = vpOverlayRefreshPlan;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.L$3 = SpillingKt.nullOutSpilledVariable(function0);
                    templateVideoEditorHost$reapplyPreviewOverlays$1.Z$0 = z;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.I$0 = i;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.Z$1 = z2;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.Z$2 = z3;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.I$1 = i4;
                    templateVideoEditorHost$reapplyPreviewOverlays$1.label = 1;
                    if (R0(function0, templateVideoEditorHost$reapplyPreviewOverlays$1) != coroutine_suspended) {
                        str3 = str;
                        str = i4;
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    th = th;
                    str = i4;
                    if (str != 0 && this.T()) {
                        this.d();
                    }
                    throw th;
                }
                if (str != 0) {
                }
                hnp.a("TemplateVideoEditorHost", "syncPreviewOverlays page=" + str2 + " reason=" + str3 + " preserveMultiSlot=" + z3 + " refreshPlan=" + vpOverlayRefreshPlan + " mutation=" + (str != 0) + " timeBpReady=" + z + " topOverlays=" + i + " sticker=" + z2);
                return Boxing.boxBoolean(true);
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = templateVideoEditorHost$reapplyPreviewOverlays$1.I$1;
                z4 = templateVideoEditorHost$reapplyPreviewOverlays$1.Z$2;
                z6 = templateVideoEditorHost$reapplyPreviewOverlays$1.Z$1;
                i = templateVideoEditorHost$reapplyPreviewOverlays$1.I$0;
                z5 = templateVideoEditorHost$reapplyPreviewOverlays$1.Z$0;
                vpOverlayRefreshPlan2 = (VpOverlayRefreshPlan) templateVideoEditorHost$reapplyPreviewOverlays$1.L$2;
                str4 = (String) templateVideoEditorHost$reapplyPreviewOverlays$1.L$1;
                str5 = (String) templateVideoEditorHost$reapplyPreviewOverlays$1.L$0;
                ResultKt.throwOnFailure(objF);
                str = i5;
                if (((Boolean) objF).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                VpOverlayRefreshPlan vpOverlayRefreshPlan3 = vpOverlayRefreshPlan2;
                z3 = z4;
                str2 = str4;
                vpOverlayRefreshPlan = vpOverlayRefreshPlan3;
                boolean z7 = z5;
                z2 = z6;
                z = z7;
                str3 = str5;
                hnp.a("TemplateVideoEditorHost", "syncPreviewOverlays page=" + str2 + " reason=" + str3 + " preserveMultiSlot=" + z3 + " refreshPlan=" + vpOverlayRefreshPlan + " mutation=" + (str != 0) + " timeBpReady=" + z + " topOverlays=" + i + " sticker=" + z2);
                return Boxing.boxBoolean(true);
            }
            int i6 = templateVideoEditorHost$reapplyPreviewOverlays$1.I$1;
            z3 = templateVideoEditorHost$reapplyPreviewOverlays$1.Z$2;
            z2 = templateVideoEditorHost$reapplyPreviewOverlays$1.Z$1;
            i = templateVideoEditorHost$reapplyPreviewOverlays$1.I$0;
            z = templateVideoEditorHost$reapplyPreviewOverlays$1.Z$0;
            function0 = (Function0) templateVideoEditorHost$reapplyPreviewOverlays$1.L$3;
            vpOverlayRefreshPlan = (VpOverlayRefreshPlan) templateVideoEditorHost$reapplyPreviewOverlays$1.L$2;
            str2 = (String) templateVideoEditorHost$reapplyPreviewOverlays$1.L$1;
            str3 = (String) templateVideoEditorHost$reapplyPreviewOverlays$1.L$0;
            ResultKt.throwOnFailure(objF);
            str = i6;
            if (str != 0) {
                templateVideoEditorHost$reapplyPreviewOverlays$1.L$0 = str3;
                templateVideoEditorHost$reapplyPreviewOverlays$1.L$1 = str2;
                templateVideoEditorHost$reapplyPreviewOverlays$1.L$2 = vpOverlayRefreshPlan;
                templateVideoEditorHost$reapplyPreviewOverlays$1.L$3 = SpillingKt.nullOutSpilledVariable(function0);
                templateVideoEditorHost$reapplyPreviewOverlays$1.Z$0 = z;
                templateVideoEditorHost$reapplyPreviewOverlays$1.I$0 = i;
                templateVideoEditorHost$reapplyPreviewOverlays$1.Z$1 = z2;
                templateVideoEditorHost$reapplyPreviewOverlays$1.Z$2 = z3;
                templateVideoEditorHost$reapplyPreviewOverlays$1.I$1 = str;
                templateVideoEditorHost$reapplyPreviewOverlays$1.label = 2;
                objF = F(str2, str3, templateVideoEditorHost$reapplyPreviewOverlays$1);
                if (objF != coroutine_suspended) {
                    VpOverlayRefreshPlan vpOverlayRefreshPlan4 = vpOverlayRefreshPlan;
                    str4 = str2;
                    z4 = z3;
                    vpOverlayRefreshPlan2 = vpOverlayRefreshPlan4;
                    boolean z8 = z2;
                    z5 = z;
                    z6 = z8;
                    str5 = str3;
                    str = str;
                    if (((Boolean) objF).booleanValue()) {
                    }
                }
                return coroutine_suspended;
            }
            if (str != 0) {
            }
            hnp.a("TemplateVideoEditorHost", "syncPreviewOverlays page=" + str2 + " reason=" + str3 + " preserveMultiSlot=" + z3 + " refreshPlan=" + vpOverlayRefreshPlan + " mutation=" + (str != 0) + " timeBpReady=" + z + " topOverlays=" + i + " sticker=" + z2);
            return Boxing.boxBoolean(true);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void l(long overlayId) {
        if (overlayId < 0) {
            return;
        }
        zgo.u0(J(), overlayId, null, Float.valueOf(this.previewOverlaysRevealed ? 1.0f : 0.0f), null, null, 26, null);
    }

    public final void l0(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        xgo xgoVarJ = J();
        long j = this.timeBgOverlayId;
        if (j >= 0) {
            xgoVarJ.z(j);
            this.timeBgOverlayId = -1L;
        }
        if (view.getVisibility() == 0) {
            w(view, previewHostWidthPx, exportTrack, layerZ);
        }
    }

    public final void m(@Nullable Bitmap backgroundMask, @Nullable Bitmap foregroundMask, @Nullable RingPreviewParams ringPreviewParams) {
        this.depthPreview.N(foregroundMask, backgroundMask, ringPreviewParams, 0.5f);
    }

    public final void m0(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        xgo xgoVarJ = J();
        long j = this.timeOverlayId;
        if (j >= 0) {
            this.gatedOverlayIds.remove(Long.valueOf(j));
            xgoVarJ.z(this.timeOverlayId);
            this.timeOverlayId = -1L;
        }
        if (view.getVisibility() != 8) {
            x(view, previewHostWidthPx, exportTrack, layerZ);
        }
    }

    @Nullable
    public final Object n(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z, boolean z2, @Nullable String str, boolean z3, @NotNull Function0<Unit> function0, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Function0<Boolean> function02, @Nullable Bitmap bitmap3, @NotNull Continuation<? super Unit> continuation) {
        Object objP = this.depthPreview.P(bitmap, bitmap2, z, z2, str, z3, function0, function1, function02, bitmap3, continuation);
        return objP == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP : Unit.INSTANCE;
    }

    public final void n0(long overlayId) {
        if (overlayId >= 0) {
            this.blackPlateOverlayId = overlayId;
        }
    }

    public final void o(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.suppressSurfaceDestroyCallbacks = false;
        this.depthPreview.r(false);
        if (this.attachedParent != parent) {
            this.depthPreview.W(parent);
            this.attachedParent = parent;
        }
        N();
    }

    public final void o0(long overlayId) {
        if (overlayId >= 0) {
            this.borderOverlayId = overlayId;
            p0(overlayId);
        }
    }

    @Nullable
    public final Object p(long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.depthPreview.getEditor().y(j, continuation);
    }

    public final void p0(long overlayId) {
        if (overlayId < 0) {
            return;
        }
        this.gatedOverlayIds.add(Long.valueOf(overlayId));
        l(overlayId);
    }

    @Nullable
    public final Object q(@NotNull Continuation<? super Unit> continuation) {
        Object objH = this.depthPreview.H(continuation);
        return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.INSTANCE;
    }

    public final void q0(long overlayId) {
        if (overlayId >= 0) {
            this.multiSlotOverlayIds.add(Long.valueOf(overlayId));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(long j, @NotNull Continuation<? super Boolean> continuation) {
        TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1 templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1;
        if (continuation instanceof TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1) {
            templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1 = (TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1) continuation;
            int i = templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1 = new TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1(this, continuation);
            }
        }
        Object obj = templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.depthPreview.f()) {
                return Boxing.boxBoolean(true);
            }
            long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 1L);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(jCoerceAtLeast, DurationUnit.MILLISECONDS);
            TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2 templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2 = new TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2(this, null);
            templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1.J$0 = j;
            templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1.J$1 = jCoerceAtLeast;
            templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1.label = 1;
            if (TimeoutKt.m6363withTimeoutOrNullKLykuaI(duration, templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$2, templateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(this.depthPreview.f());
    }

    public final void r0(long overlayId) {
        if (overlayId >= 0) {
            this.shadeOverlayIds.add(Long.valueOf(overlayId));
        }
    }

    @Nullable
    public final Object s(boolean z, long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.depthPreview.S(z, j, continuation);
    }

    public final void s0(long overlayId) {
        if (overlayId >= 0) {
            this.stickerOverlayId = overlayId;
        }
    }

    @Nullable
    public final Object t(long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.depthPreview.getEditor().D(j, continuation);
    }

    public final void t0(@NotNull String refreshKey, long overlayId) {
        Long lPut;
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        if (overlayId < 0 || refreshKey.length() == 0 || (lPut = this.topOverlayIds.put(refreshKey, Long.valueOf(overlayId))) == null || lPut.longValue() == overlayId || lPut.longValue() < 0) {
            return;
        }
        J().z(lPut.longValue());
    }

    public final void u(boolean deferStaticOverlays) {
        this.depthPreview.s(deferStaticOverlays);
    }

    public final void u0() {
        B();
        this.suppressSurfaceDestroyCallbacks = true;
        try {
            this.depthPreview.release();
            this.suppressSurfaceDestroyCallbacks = false;
            this.attachedParent = null;
            this.depthPreview = H();
            N();
        } catch (Throwable th) {
            this.suppressSurfaceDestroyCallbacks = false;
            throw th;
        }
    }

    public final void v() {
        this.depthPreview.w();
    }

    public final void v0() {
        xgo xgoVarJ = J();
        long j = this.blackPlateOverlayId;
        if (j >= 0) {
            xgoVarJ.z(j);
            this.blackPlateOverlayId = -1L;
        }
    }

    public final long w(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        xgo xgoVarJ = J();
        long j = this.timeBgOverlayId;
        if (j >= 0) {
            zgo.u0(xgoVarJ, j, Integer.valueOf(layerZ), null, null, exportTrack, 12, null);
            return this.timeBgOverlayId;
        }
        long jF0 = xgoVarJ.f0(this.context, new dzd.CustomView(view, layerZ, 0.0f, false, exportTrack != DepthOverlayExportTrack.PREVIEW_ONLY, exportTrack, 12, null), RangesKt.coerceAtLeast(previewHostWidthPx, 1));
        if (jF0 >= 0) {
            this.timeBgOverlayId = jF0;
        }
        return jF0;
    }

    public final void w0() {
        xgo xgoVarJ = J();
        long j = this.borderOverlayId;
        if (j >= 0) {
            this.gatedOverlayIds.remove(Long.valueOf(j));
            xgoVarJ.z(this.borderOverlayId);
            this.borderOverlayId = -1L;
        }
    }

    public final long x(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        xgo xgoVarJ = J();
        long j = this.timeOverlayId;
        if (j >= 0) {
            zgo.u0(xgoVarJ, j, Integer.valueOf(layerZ), null, null, exportTrack, 12, null);
            return this.timeOverlayId;
        }
        long jF0 = xgoVarJ.f0(this.context, new dzd.CustomView(view, layerZ, this.previewOverlaysRevealed ? 1.0f : 0.0f, false, false, exportTrack, 24, null), RangesKt.coerceAtLeast(previewHostWidthPx, 1));
        if (jF0 >= 0) {
            this.timeOverlayId = jF0;
            p0(jF0);
        }
        return jF0;
    }

    public final void x0(@NotNull VpOverlayRefreshPlan refreshPlan) {
        Intrinsics.checkNotNullParameter(refreshPlan, "refreshPlan");
        xgo xgoVarJ = J();
        if (refreshPlan.getTopOverlays()) {
            Set<String> setG = refreshPlan.g();
            if (setG == null) {
                Collection<Long> collectionValues = this.topOverlayIds.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (Long l : collectionValues) {
                    if (l.longValue() >= 0) {
                        Intrinsics.checkNotNull(l);
                        xgoVarJ.z(l.longValue());
                    }
                }
                this.topOverlayIds.clear();
            } else {
                Iterator<T> it = setG.iterator();
                while (it.hasNext()) {
                    Long lRemove = this.topOverlayIds.remove((String) it.next());
                    if (lRemove != null) {
                        long jLongValue = lRemove.longValue();
                        if (jLongValue >= 0) {
                            xgoVarJ.z(jLongValue);
                        }
                    }
                }
            }
        }
        if (refreshPlan.getSticker()) {
            long j = this.stickerOverlayId;
            if (j >= 0) {
                xgoVarJ.z(j);
                this.stickerOverlayId = -1L;
            }
        }
        if (refreshPlan.getBorder()) {
            w0();
            v0();
        }
        if (refreshPlan.getMask()) {
            C0();
        }
        if (refreshPlan.getTimeDigits()) {
            long j2 = this.timeOverlayId;
            if (j2 >= 0) {
                this.gatedOverlayIds.remove(Long.valueOf(j2));
                xgoVarJ.z(this.timeOverlayId);
                this.timeOverlayId = -1L;
            }
        }
        if (refreshPlan.getTimeBackground()) {
            long j3 = this.timeBgOverlayId;
            if (j3 >= 0) {
                xgoVarJ.z(j3);
                this.timeBgOverlayId = -1L;
            }
        }
    }

    public final boolean y(boolean requirePortraitForVideo) {
        if (this.depthPreview.C()) {
            return false;
        }
        return !requirePortraitForVideo || L();
    }

    @NotNull
    public final ic4 z() {
        return this.depthPreview.x();
    }

    public final void z0() {
        A0();
        y0(this, null, 1, null);
    }
}
