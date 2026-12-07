package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.business.legacy.creation.album.bean.FrontBgStatus;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.jc4;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.rtm;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\bR\n\u0002\u0010\u0000\n\u0002\bj\b\u0087\b\u0018\u0000 ©\u00022\u00020\u0001:\u0002ª\u0002Bé\u0005\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u001e\u0012\b\b\u0002\u0010#\u001a\u00020\u001e\u0012\b\b\u0002\u0010$\u001a\u00020\u001e\u0012\b\b\u0002\u0010%\u001a\u00020\u001e\u0012\b\b\u0002\u0010'\u001a\u00020&\u0012\b\b\u0002\u0010(\u001a\u00020\u001e\u0012\b\b\u0002\u0010)\u001a\u00020\u001e\u0012\b\b\u0002\u0010*\u001a\u00020\u001e\u0012\b\b\u0002\u0010,\u001a\u00020+\u0012\b\b\u0002\u0010-\u001a\u00020+\u0012\b\b\u0002\u0010.\u001a\u00020+\u0012\b\b\u0002\u0010/\u001a\u00020\u0013\u0012\b\b\u0002\u00100\u001a\u00020\u0013\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u00105\u001a\u00020\u001e\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u00109\u001a\u000208\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010<\u001a\u00020;\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010A\u001a\u00020+\u0012\b\b\u0002\u0010B\u001a\u00020+\u0012\b\b\u0002\u0010C\u001a\u00020+\u0012\b\b\u0002\u0010D\u001a\u00020+\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010F\u001a\u00020\u001e\u0012\b\b\u0002\u0010G\u001a\u00020\u001e\u0012\b\b\u0002\u0010I\u001a\u00020H\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\u001e¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\u001e¢\u0006\u0004\bU\u0010TJ\r\u0010V\u001a\u00020\u001e¢\u0006\u0004\bV\u0010TJ\r\u0010W\u001a\u00020\u001e¢\u0006\u0004\bW\u0010TJ\r\u0010X\u001a\u00020\u001e¢\u0006\u0004\bX\u0010TJ\r\u0010Y\u001a\u00020\u001e¢\u0006\u0004\bY\u0010TJ\r\u0010Z\u001a\u00020\u001e¢\u0006\u0004\bZ\u0010TJ%\u0010]\u001a\u00020\u00002\u0016\b\u0002\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\n0[¢\u0006\u0004\b]\u0010^J)\u0010a\u001a\u00020\u00002\u0006\u0010`\u001a\u00020_2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u0004\u0018\u00010c¢\u0006\u0004\bd\u0010eJ\u0015\u0010g\u001a\u00020\u00002\u0006\u0010f\u001a\u00020c¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\u0013¢\u0006\u0004\bi\u0010jJ\u001d\u0010o\u001a\u00020n2\u0006\u0010l\u001a\u00020k2\u0006\u0010m\u001a\u00020\u0013¢\u0006\u0004\bo\u0010pJ\u0012\u0010q\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bq\u0010rJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bs\u0010rJ\u0012\u0010t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bt\u0010rJ\u0012\u0010u\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bu\u0010rJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bv\u0010rJ\u0012\u0010w\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bw\u0010rJ\u0012\u0010x\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bx\u0010rJ\u0012\u0010y\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\by\u0010zJ\u0012\u0010{\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b{\u0010zJ\u0012\u0010|\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b|\u0010zJ\u0012\u0010}\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b}\u0010zJ\u0012\u0010~\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b~\u0010zJ\u0012\u0010\u007f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u007f\u0010zJ\u0013\u0010\u0080\u0001\u001a\u00020\u0011HÆ\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0012\u0010\u0082\u0001\u001a\u00020\u0013HÆ\u0003¢\u0006\u0005\b\u0082\u0001\u0010jJ\u0012\u0010\u0083\u0001\u001a\u00020\u0013HÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010jJ\u0012\u0010\u0084\u0001\u001a\u00020\u0013HÆ\u0003¢\u0006\u0005\b\u0084\u0001\u0010jJ\u0012\u0010\u0085\u0001\u001a\u00020\u0013HÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010jJ\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010rJ\u0014\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0087\u0001\u0010rJ\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010rJ\u0014\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0089\u0001\u0010rJ\u0014\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008a\u0001\u0010rJ\u0014\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008b\u0001\u0010rJ\u0012\u0010\u008c\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u008c\u0001\u0010TJ\u0014\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008d\u0001\u0010rJ\u0014\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008e\u0001\u0010rJ\u0012\u0010\u008f\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u008f\u0001\u0010TJ\u0012\u0010\u0090\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u0090\u0001\u0010TJ\u0012\u0010\u0091\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u0091\u0001\u0010TJ\u0012\u0010\u0092\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u0092\u0001\u0010TJ\u0013\u0010\u0093\u0001\u001a\u00020&HÆ\u0003¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0012\u0010\u0095\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u0095\u0001\u0010TJ\u0012\u0010\u0096\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u0096\u0001\u0010TJ\u0012\u0010\u0097\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b\u0097\u0001\u0010TJ\u0013\u0010\u0098\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0013\u0010\u009a\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b\u009a\u0001\u0010\u0099\u0001J\u0013\u0010\u009b\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b\u009b\u0001\u0010\u0099\u0001J\u0012\u0010\u009c\u0001\u001a\u00020\u0013HÆ\u0003¢\u0006\u0005\b\u009c\u0001\u0010jJ\u0012\u0010\u009d\u0001\u001a\u00020\u0013HÆ\u0003¢\u0006\u0005\b\u009d\u0001\u0010jJ\u0014\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u009e\u0001\u0010rJ\u0015\u0010\u009f\u0001\u001a\u0004\u0018\u000102HÆ\u0003¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0014\u0010¡\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b¡\u0001\u0010rJ\u0012\u0010¢\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b¢\u0001\u0010TJ\u0014\u0010£\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b£\u0001\u0010rJ\u0014\u0010¤\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b¤\u0001\u0010rJ\u0013\u0010¥\u0001\u001a\u000208HÆ\u0003¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0014\u0010§\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0005\b§\u0001\u0010zJ\u0013\u0010¨\u0001\u001a\u00020;HÆ\u0003¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0014\u0010ª\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\bª\u0001\u0010rJ\u0014\u0010«\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b«\u0001\u0010rJ\u0014\u0010¬\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b¬\u0001\u0010rJ\u0014\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u00ad\u0001\u0010rJ\u0013\u0010®\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b®\u0001\u0010\u0099\u0001J\u0013\u0010¯\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b¯\u0001\u0010\u0099\u0001J\u0013\u0010°\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b°\u0001\u0010\u0099\u0001J\u0013\u0010±\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b±\u0001\u0010\u0099\u0001J\u0014\u0010²\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b²\u0001\u0010rJ\u0012\u0010³\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b³\u0001\u0010TJ\u0012\u0010´\u0001\u001a\u00020\u001eHÆ\u0003¢\u0006\u0005\b´\u0001\u0010TJ\u0013\u0010µ\u0001\u001a\u00020HHÆ\u0003¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0014\u0010·\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b·\u0001\u0010rJ\u0014\u0010¸\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b¸\u0001\u0010rJ\u0014\u0010¹\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b¹\u0001\u0010rJ\u0014\u0010º\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0005\bº\u0001\u0010zJ\u0019\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020O0NHÆ\u0003¢\u0006\u0006\b»\u0001\u0010¼\u0001Jõ\u0005\u0010½\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020\u001e2\b\b\u0002\u0010$\u001a\u00020\u001e2\b\b\u0002\u0010%\u001a\u00020\u001e2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020\u001e2\b\b\u0002\u0010)\u001a\u00020\u001e2\b\b\u0002\u0010*\u001a\u00020\u001e2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020+2\b\b\u0002\u0010/\u001a\u00020\u00132\b\b\u0002\u00100\u001a\u00020\u00132\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u00105\u001a\u00020\u001e2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u00109\u001a\u0002082\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010<\u001a\u00020;2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010A\u001a\u00020+2\b\b\u0002\u0010B\u001a\u00020+2\b\b\u0002\u0010C\u001a\u00020+2\b\b\u0002\u0010D\u001a\u00020+2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010F\u001a\u00020\u001e2\b\b\u0002\u0010G\u001a\u00020\u001e2\b\b\u0002\u0010I\u001a\u00020H2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020O0NHÆ\u0001¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0012\u0010¿\u0001\u001a\u00020\u0002HÖ\u0001¢\u0006\u0005\b¿\u0001\u0010rJ\u0012\u0010À\u0001\u001a\u00020\u0013HÖ\u0001¢\u0006\u0005\bÀ\u0001\u0010jJ\u001f\u0010Ã\u0001\u001a\u00020\u001e2\n\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u0001HÖ\u0003¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001R\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010Å\u0001\u001a\u0005\bÆ\u0001\u0010rR\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0004\u0010Å\u0001\u001a\u0005\bÇ\u0001\u0010rR\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010Å\u0001\u001a\u0005\bÈ\u0001\u0010rR\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0006\u0010Å\u0001\u001a\u0005\bÉ\u0001\u0010rR\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010Å\u0001\u001a\u0005\bÊ\u0001\u0010rR\u001b\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\b\u0010Å\u0001\u001a\u0005\bË\u0001\u0010rR\u001b\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\t\u0010Å\u0001\u001a\u0005\bÌ\u0001\u0010rR#\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u0016\n\u0005\b\u000b\u0010Í\u0001\u0012\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0005\bÎ\u0001\u0010zR#\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u0016\n\u0005\b\f\u0010Í\u0001\u0012\u0006\bÒ\u0001\u0010Ð\u0001\u001a\u0005\bÑ\u0001\u0010zR0\u0010\r\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0005\b\r\u0010Í\u0001\u0012\u0006\bÖ\u0001\u0010Ð\u0001\u001a\u0005\bÓ\u0001\u0010z\"\u0006\bÔ\u0001\u0010Õ\u0001R0\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0005\b\u000e\u0010Í\u0001\u0012\u0006\bÙ\u0001\u0010Ð\u0001\u001a\u0005\b×\u0001\u0010z\"\u0006\bØ\u0001\u0010Õ\u0001R0\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0005\b\u000f\u0010Í\u0001\u0012\u0006\bÜ\u0001\u0010Ð\u0001\u001a\u0005\bÚ\u0001\u0010z\"\u0006\bÛ\u0001\u0010Õ\u0001R0\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0005\b\u0010\u0010Í\u0001\u0012\u0006\bß\u0001\u0010Ð\u0001\u001a\u0005\bÝ\u0001\u0010z\"\u0006\bÞ\u0001\u0010Õ\u0001R\u001a\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\u000f\n\u0005\b\u0012\u0010à\u0001\u001a\u0006\bá\u0001\u0010\u0081\u0001R\u0019\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0014\u0010â\u0001\u001a\u0005\bã\u0001\u0010jR\u0019\u0010\u0015\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0015\u0010â\u0001\u001a\u0005\bä\u0001\u0010jR\u0019\u0010\u0016\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0016\u0010â\u0001\u001a\u0005\bå\u0001\u0010jR\u0019\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010â\u0001\u001a\u0005\bæ\u0001\u0010jR\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010Å\u0001\u001a\u0005\bç\u0001\u0010rR\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0019\u0010Å\u0001\u001a\u0005\bè\u0001\u0010rR\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010Å\u0001\u001a\u0005\bé\u0001\u0010rR\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u001b\u0010Å\u0001\u001a\u0005\bê\u0001\u0010rR\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u001c\u0010Å\u0001\u001a\u0005\bë\u0001\u0010rR\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010Å\u0001\u001a\u0005\bì\u0001\u0010rR\u0019\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010í\u0001\u001a\u0005\bî\u0001\u0010TR\u001b\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b \u0010Å\u0001\u001a\u0005\bï\u0001\u0010rR\u001b\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b!\u0010Å\u0001\u001a\u0005\bð\u0001\u0010rR\u0019\u0010\"\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b\"\u0010í\u0001\u001a\u0005\bñ\u0001\u0010TR\u0019\u0010#\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b#\u0010í\u0001\u001a\u0005\bò\u0001\u0010TR\u0019\u0010$\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b$\u0010í\u0001\u001a\u0005\bó\u0001\u0010TR\u0019\u0010%\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b%\u0010í\u0001\u001a\u0005\bô\u0001\u0010TR\u001a\u0010'\u001a\u00020&8\u0006¢\u0006\u000f\n\u0005\b'\u0010õ\u0001\u001a\u0006\bö\u0001\u0010\u0094\u0001R\u0019\u0010(\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b(\u0010í\u0001\u001a\u0005\b÷\u0001\u0010TR\u0019\u0010)\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b)\u0010í\u0001\u001a\u0005\bø\u0001\u0010TR\u0019\u0010*\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b*\u0010í\u0001\u001a\u0005\bù\u0001\u0010TR\u001a\u0010,\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\b,\u0010ú\u0001\u001a\u0006\bû\u0001\u0010\u0099\u0001R\u001a\u0010-\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\b-\u0010ú\u0001\u001a\u0006\bü\u0001\u0010\u0099\u0001R\u001a\u0010.\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\b.\u0010ú\u0001\u001a\u0006\bý\u0001\u0010\u0099\u0001R\u0019\u0010/\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b/\u0010â\u0001\u001a\u0005\bþ\u0001\u0010jR\u0019\u00100\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b0\u0010â\u0001\u001a\u0005\bÿ\u0001\u0010jR(\u00101\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b1\u0010Å\u0001\u001a\u0005\b\u0080\u0002\u0010r\"\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001c\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\u000f\n\u0005\b3\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010 \u0001R\u001b\u00104\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b4\u0010Å\u0001\u001a\u0005\b\u0085\u0002\u0010rR\u0019\u00105\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b5\u0010í\u0001\u001a\u0005\b\u0086\u0002\u0010TR\u001b\u00106\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b6\u0010Å\u0001\u001a\u0005\b\u0087\u0002\u0010rR\u001b\u00107\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b7\u0010Å\u0001\u001a\u0005\b\u0088\u0002\u0010rR\u001a\u00109\u001a\u0002088\u0006¢\u0006\u000f\n\u0005\b9\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010¦\u0001R0\u0010:\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0005\b:\u0010Í\u0001\u0012\u0006\b\u008d\u0002\u0010Ð\u0001\u001a\u0005\b\u008b\u0002\u0010z\"\u0006\b\u008c\u0002\u0010Õ\u0001R\u001a\u0010<\u001a\u00020;8\u0006¢\u0006\u000f\n\u0005\b<\u0010\u008e\u0002\u001a\u0006\b\u008f\u0002\u0010©\u0001R\u001b\u0010=\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b=\u0010Å\u0001\u001a\u0005\b\u0090\u0002\u0010rR\u001b\u0010>\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b>\u0010Å\u0001\u001a\u0005\b\u0091\u0002\u0010rR\u001b\u0010?\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b?\u0010Å\u0001\u001a\u0005\b\u0092\u0002\u0010rR\u001b\u0010@\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b@\u0010Å\u0001\u001a\u0005\b\u0093\u0002\u0010rR\u001a\u0010A\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\bA\u0010ú\u0001\u001a\u0006\b\u0094\u0002\u0010\u0099\u0001R\u001a\u0010B\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\bB\u0010ú\u0001\u001a\u0006\b\u0095\u0002\u0010\u0099\u0001R\u001a\u0010C\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\bC\u0010ú\u0001\u001a\u0006\b\u0096\u0002\u0010\u0099\u0001R\u001a\u0010D\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\bD\u0010ú\u0001\u001a\u0006\b\u0097\u0002\u0010\u0099\u0001R\u001b\u0010E\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bE\u0010Å\u0001\u001a\u0005\b\u0098\u0002\u0010rR\u0019\u0010F\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\bF\u0010í\u0001\u001a\u0005\b\u0099\u0002\u0010TR\u0019\u0010G\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\bG\u0010í\u0001\u001a\u0005\b\u009a\u0002\u0010TR\u001a\u0010I\u001a\u00020H8\u0006¢\u0006\u000f\n\u0005\bI\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010¶\u0001R\u001b\u0010J\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bJ\u0010Å\u0001\u001a\u0005\b\u009d\u0002\u0010rR\u001b\u0010K\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bK\u0010Å\u0001\u001a\u0005\b\u009e\u0002\u0010rR\u001b\u0010L\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bL\u0010Å\u0001\u001a\u0005\b\u009f\u0002\u0010rR0\u0010M\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0005\bM\u0010Í\u0001\u0012\u0006\b¢\u0002\u0010Ð\u0001\u001a\u0005\b \u0002\u0010z\"\u0006\b¡\u0002\u0010Õ\u0001R \u0010P\u001a\b\u0012\u0004\u0012\u00020O0N8\u0006¢\u0006\u000f\n\u0005\bP\u0010£\u0002\u001a\u0006\b¤\u0002\u0010¼\u0001R\u0014\u0010¦\u0002\u001a\u0002028F¢\u0006\b\u001a\u0006\b¥\u0002\u0010 \u0001R\u0013\u0010¨\u0002\u001a\u00020\u001e8F¢\u0006\u0007\u001a\u0005\b§\u0002\u0010T¨\u0006«\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Landroid/os/Parcelable;", "", "bgPath", "fgPath", "overlayMaskPath", "bgMaskPath", "fgMaskPath", "videoFgMaskPath", "borderPath", "Landroid/graphics/Bitmap;", "maskPath", TtmlNode.ATTR_TTS_ORIGIN, "bgMask", "fgMask", "videoFgMask", OutlinedTextFieldKt.BorderId, "Lcom/heytap/health/watch/watchface/business/legacy/creation/album/bean/FrontBgStatus;", "fgStatus", "", "positionX", "positionY", "widthPx", "heightPx", "widgetId", "relatedId", "dataSourceId", "text", "sourceUri", "cover", "", "motionEnabled", "presetImagePath", "userImagePath", "userImageReplaced", "dofEnabled", "penetrationEnabled", "behindTime", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "contentType", "locked", "edgeLimit", "cutoutEnabled", "", "contentScale", "contentTranslateX", "contentTranslateY", "contentViewWidth", "contentViewHeight", "bgColor", "Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "matched", "bgShadeMask", "bgShadeNotTint", "dofBitmapPath", "dofMaskPath", "", "editVersion", "dofBitmap", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "videoMaskUri", "videoStrokeMaskUri", "videoFusedUri", "videoFusionModeName", "textureWindowVisibleW", "textureWindowVisibleH", "textureWindowPanX", "textureWindowPanY", "videoContentKey", "videoDof", "frameSplit", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "strokeParams", "borderDofBitmapPath", "strokeCoverImagePath", "strokeBlackSourceVideoPath", "borderDofBitmap", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", "guideLines", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/heytap/health/watch/watchface/business/legacy/creation/album/bean/FrontBgStatus;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZZZLcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;ZZZFFFIILjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLandroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFFFLjava/lang/String;ZZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/util/List;)V", "isUninitializedContentTransform", "()Z", "isVideoSlot", "isVideoType", "isMulti", "isCoop", "isLinkage", "isSupportDofByMask", "Lkotlin/Function1;", "decode", "validBitmap", "(Lkotlin/jvm/functions/Function1;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Landroid/net/Uri;", "pickUri", "forRepickedMedia", "(Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/oplus/aiunit/vision/ic4;", "readPersistedCropRegion", "()Lcom/oplus/aiunit/vision/ic4;", "region", "withPersistedCropRegion", "(Lcom/oplus/aiunit/vision/ic4;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Landroid/graphics/Bitmap;", "component9", "component10", "component11", "component12", "component13", "component14", "()Lcom/heytap/health/watch/watchface/business/legacy/creation/album/bean/FrontBgStatus;", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "component33", "component34", "component35", "component36", "()F", "component37", "component38", "component39", "component40", "component41", "component42", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "component43", "component44", "component45", "component46", "component47", "()J", "component48", "component49", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component60", "component61", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "component62", "component63", "component64", "component65", "component66", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/heytap/health/watch/watchface/business/legacy/creation/album/bean/FrontBgStatus;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZZZLcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;ZZZFFFIILjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLandroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFFFLjava/lang/String;ZZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBgPath", "getFgPath", "getOverlayMaskPath", "getBgMaskPath", "getFgMaskPath", "getVideoFgMaskPath", "getBorderPath", "Landroid/graphics/Bitmap;", "getMaskPath", "getMaskPath$annotations", "()V", "getOrigin", "getOrigin$annotations", "getBgMask", "setBgMask", "(Landroid/graphics/Bitmap;)V", "getBgMask$annotations", "getFgMask", "setFgMask", "getFgMask$annotations", "getVideoFgMask", "setVideoFgMask", "getVideoFgMask$annotations", "getBorder", "setBorder", "getBorder$annotations", "Lcom/heytap/health/watch/watchface/business/legacy/creation/album/bean/FrontBgStatus;", "getFgStatus", "I", "getPositionX", "getPositionY", "getWidthPx", "getHeightPx", "getWidgetId", "getRelatedId", "getDataSourceId", "getText", "getSourceUri", "getCover", "Z", "getMotionEnabled", "getPresetImagePath", "getUserImagePath", "getUserImageReplaced", "getDofEnabled", "getPenetrationEnabled", "getBehindTime", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "getContentType", "getLocked", "getEdgeLimit", "getCutoutEnabled", UserInfo.SEX_FEMALE, "getContentScale", "getContentTranslateX", "getContentTranslateY", "getContentViewWidth", "getContentViewHeight", "getBgColor", "setBgColor", "(Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "getMatched", "getBgShadeMask", "getBgShadeNotTint", "getDofBitmapPath", "getDofMaskPath", "J", "getEditVersion", "getDofBitmap", "setDofBitmap", "getDofBitmap$annotations", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "getMediaType", "getVideoMaskUri", "getVideoStrokeMaskUri", "getVideoFusedUri", "getVideoFusionModeName", "getTextureWindowVisibleW", "getTextureWindowVisibleH", "getTextureWindowPanX", "getTextureWindowPanY", "getVideoContentKey", "getVideoDof", "getFrameSplit", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "getStrokeParams", "getBorderDofBitmapPath", "getStrokeCoverImagePath", "getStrokeBlackSourceVideoPath", "getBorderDofBitmap", "setBorderDofBitmap", "getBorderDofBitmap$annotations", "Ljava/util/List;", "getGuideLines", "getMatchedColors", "matchedColors", "getHasContentTransform", "hasContentTransform", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageItem.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,447:1\n1#2:448\n*E\n"})
/* loaded from: classes2.dex */
public final /* data */ class TemplateImageItem implements Parcelable {
    public static final int BG_COLOR_PICK_EYEDROPPER = 1;
    public static final int BG_COLOR_PICK_INVERT = 3;
    public static final int BG_COLOR_PICK_NONE = 0;
    public static final int BG_COLOR_PICK_RAINBOW = 2;

    @NotNull
    public static final String COOP_VIDEO_TRANSPARENT_BG = "#00000000";
    public static final int DEFAULT_HEIGHT = 450;
    public static final int DEFAULT_WIDTH = 390;
    private final boolean behindTime;

    @Nullable
    private String bgColor;

    @Nullable
    private Bitmap bgMask;

    @Nullable
    private final String bgMaskPath;

    @Nullable
    private final String bgPath;

    @Nullable
    private final String bgShadeMask;
    private final boolean bgShadeNotTint;

    @Nullable
    private Bitmap border;

    @Nullable
    private Bitmap borderDofBitmap;

    @Nullable
    private final String borderDofBitmapPath;

    @Nullable
    private final String borderPath;
    private final float contentScale;
    private final float contentTranslateX;
    private final float contentTranslateY;

    @NotNull
    private final ImageContentType contentType;
    private final int contentViewHeight;
    private final int contentViewWidth;

    @Nullable
    private final String cover;
    private final boolean cutoutEnabled;

    @Nullable
    private final String dataSourceId;

    @Nullable
    private Bitmap dofBitmap;

    @Nullable
    private final String dofBitmapPath;
    private final boolean dofEnabled;

    @Nullable
    private final String dofMaskPath;
    private final boolean edgeLimit;
    private final long editVersion;

    @Nullable
    private Bitmap fgMask;

    @Nullable
    private final String fgMaskPath;

    @Nullable
    private final String fgPath;

    @NotNull
    private final FrontBgStatus fgStatus;
    private final boolean frameSplit;

    @NotNull
    private final List<TemplateGuideLine> guideLines;
    private final int heightPx;
    private final boolean locked;

    @Nullable
    private final Bitmap maskPath;

    @Nullable
    private final MatchedColorInfo matched;

    @NotNull
    private final TemplateSlotMediaType mediaType;
    private final boolean motionEnabled;

    @Nullable
    private final Bitmap origin;

    @Nullable
    private final String overlayMaskPath;
    private final boolean penetrationEnabled;
    private final int positionX;
    private final int positionY;

    @Nullable
    private final String presetImagePath;

    @Nullable
    private final String relatedId;

    @Nullable
    private final String sourceUri;

    @Nullable
    private final String strokeBlackSourceVideoPath;

    @Nullable
    private final String strokeCoverImagePath;

    @NotNull
    private final TemplateStrokeParams strokeParams;

    @Nullable
    private final String text;
    private final float textureWindowPanX;
    private final float textureWindowPanY;
    private final float textureWindowVisibleH;
    private final float textureWindowVisibleW;

    @Nullable
    private final String userImagePath;
    private final boolean userImageReplaced;

    @Nullable
    private final String videoContentKey;
    private final boolean videoDof;

    @Nullable
    private Bitmap videoFgMask;

    @Nullable
    private final String videoFgMaskPath;

    @Nullable
    private final String videoFusedUri;

    @Nullable
    private final String videoFusionModeName;

    @Nullable
    private final String videoMaskUri;

    @Nullable
    private final String videoStrokeMaskUri;

    @Nullable
    private final String widgetId;
    private final int widthPx;
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<TemplateImageItem> CREATOR = new b();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<TemplateImageItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TemplateImageItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            FrontBgStatus frontBgStatusValueOf = FrontBgStatus.valueOf(parcel.readString());
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0;
            boolean z4 = parcel.readInt() != 0;
            boolean z5 = parcel.readInt() != 0;
            ImageContentType imageContentTypeValueOf = ImageContentType.valueOf(parcel.readString());
            boolean z6 = parcel.readInt() != 0;
            boolean z7 = parcel.readInt() != 0;
            boolean z8 = parcel.readInt() != 0;
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            String string16 = parcel.readString();
            MatchedColorInfo matchedColorInfoCreateFromParcel = parcel.readInt() == 0 ? null : MatchedColorInfo.CREATOR.createFromParcel(parcel);
            String string17 = parcel.readString();
            boolean z9 = parcel.readInt() != 0;
            String string18 = parcel.readString();
            String string19 = parcel.readString();
            long j = parcel.readLong();
            TemplateSlotMediaType templateSlotMediaTypeValueOf = TemplateSlotMediaType.valueOf(parcel.readString());
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            float f4 = parcel.readFloat();
            float f5 = parcel.readFloat();
            float f6 = parcel.readFloat();
            float f7 = parcel.readFloat();
            String string24 = parcel.readString();
            boolean z10 = parcel.readInt() != 0;
            boolean z11 = parcel.readInt() != 0;
            TemplateStrokeParams templateStrokeParamsCreateFromParcel = TemplateStrokeParams.CREATOR.createFromParcel(parcel);
            String string25 = parcel.readString();
            String string26 = parcel.readString();
            String string27 = parcel.readString();
            int i7 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList.add(TemplateGuideLine.CREATOR.createFromParcel(parcel));
            }
            return new TemplateImageItem(string, string2, string3, string4, string5, string6, string7, null, null, null, null, null, null, frontBgStatusValueOf, i, i2, i3, i4, string8, string9, string10, string11, string12, string13, z, string14, string15, z2, z3, z4, z5, imageContentTypeValueOf, z6, z7, z8, f, f2, f3, i5, i6, string16, matchedColorInfoCreateFromParcel, string17, z9, string18, string19, j, null, templateSlotMediaTypeValueOf, string20, string21, string22, string23, f4, f5, f6, f7, string24, z10, z11, templateStrokeParamsCreateFromParcel, string25, string26, string27, null, arrayList, 8064, 32768, 1, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TemplateImageItem[] newArray(int i) {
            return new TemplateImageItem[i];
        }
    }

    public TemplateImageItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1, 3, null);
    }

    public static /* synthetic */ TemplateImageItem copy$default(TemplateImageItem templateImageItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, Bitmap bitmap5, Bitmap bitmap6, FrontBgStatus frontBgStatus, int i, int i2, int i3, int i4, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, String str14, String str15, boolean z2, boolean z3, boolean z4, boolean z5, ImageContentType imageContentType, boolean z6, boolean z7, boolean z8, float f, float f2, float f3, int i5, int i6, String str16, MatchedColorInfo matchedColorInfo, String str17, boolean z9, String str18, String str19, long j, Bitmap bitmap7, TemplateSlotMediaType templateSlotMediaType, String str20, String str21, String str22, String str23, float f4, float f5, float f6, float f7, String str24, boolean z10, boolean z11, TemplateStrokeParams templateStrokeParams, String str25, String str26, String str27, Bitmap bitmap8, List list, int i7, int i8, int i9, Object obj) {
        List list2;
        Bitmap bitmap9;
        String str28;
        String str29;
        String str30;
        String str31;
        float f8;
        float f9;
        float f10;
        float f11;
        String str32;
        boolean z12;
        boolean z13;
        TemplateStrokeParams templateStrokeParams2;
        String str33;
        String str34;
        String str35;
        TemplateSlotMediaType templateSlotMediaType2;
        float f12;
        float f13;
        float f14;
        int i10;
        int i11;
        String str36;
        MatchedColorInfo matchedColorInfo2;
        String str37;
        boolean z14;
        String str38;
        String str39;
        long j2;
        Bitmap bitmap10;
        String str40;
        String str41;
        String str42;
        boolean z15;
        String str43;
        String str44;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        ImageContentType imageContentType2;
        boolean z20;
        boolean z21;
        boolean z22;
        int i12;
        Bitmap bitmap11;
        Bitmap bitmap12;
        Bitmap bitmap13;
        Bitmap bitmap14;
        Bitmap bitmap15;
        Bitmap bitmap16;
        FrontBgStatus frontBgStatus2;
        int i13;
        int i14;
        int i15;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51;
        String str52;
        String str53;
        String str54 = (i7 & 1) != 0 ? templateImageItem.bgPath : str;
        String str55 = (i7 & 2) != 0 ? templateImageItem.fgPath : str2;
        String str56 = (i7 & 4) != 0 ? templateImageItem.overlayMaskPath : str3;
        String str57 = (i7 & 8) != 0 ? templateImageItem.bgMaskPath : str4;
        String str58 = (i7 & 16) != 0 ? templateImageItem.fgMaskPath : str5;
        String str59 = (i7 & 32) != 0 ? templateImageItem.videoFgMaskPath : str6;
        String str60 = (i7 & 64) != 0 ? templateImageItem.borderPath : str7;
        Bitmap bitmap17 = (i7 & 128) != 0 ? templateImageItem.maskPath : bitmap;
        Bitmap bitmap18 = (i7 & 256) != 0 ? templateImageItem.origin : bitmap2;
        Bitmap bitmap19 = (i7 & 512) != 0 ? templateImageItem.bgMask : bitmap3;
        Bitmap bitmap20 = (i7 & 1024) != 0 ? templateImageItem.fgMask : bitmap4;
        Bitmap bitmap21 = (i7 & 2048) != 0 ? templateImageItem.videoFgMask : bitmap5;
        Bitmap bitmap22 = (i7 & 4096) != 0 ? templateImageItem.border : bitmap6;
        String str61 = str54;
        FrontBgStatus frontBgStatus3 = (i7 & 8192) != 0 ? templateImageItem.fgStatus : frontBgStatus;
        int i16 = (i7 & 16384) != 0 ? templateImageItem.positionX : i;
        int i17 = (i7 & 32768) != 0 ? templateImageItem.positionY : i2;
        int i18 = (i7 & 65536) != 0 ? templateImageItem.widthPx : i3;
        int i19 = (i7 & 131072) != 0 ? templateImageItem.heightPx : i4;
        String str62 = (i7 & 262144) != 0 ? templateImageItem.widgetId : str8;
        String str63 = (i7 & 524288) != 0 ? templateImageItem.relatedId : str9;
        String str64 = (i7 & 1048576) != 0 ? templateImageItem.dataSourceId : str10;
        String str65 = (i7 & 2097152) != 0 ? templateImageItem.text : str11;
        String str66 = (i7 & 4194304) != 0 ? templateImageItem.sourceUri : str12;
        String str67 = (i7 & 8388608) != 0 ? templateImageItem.cover : str13;
        boolean z23 = (i7 & 16777216) != 0 ? templateImageItem.motionEnabled : z;
        String str68 = (i7 & 33554432) != 0 ? templateImageItem.presetImagePath : str14;
        String str69 = (i7 & 67108864) != 0 ? templateImageItem.userImagePath : str15;
        boolean z24 = (i7 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? templateImageItem.userImageReplaced : z2;
        boolean z25 = (i7 & 268435456) != 0 ? templateImageItem.dofEnabled : z3;
        boolean z26 = (i7 & 536870912) != 0 ? templateImageItem.penetrationEnabled : z4;
        boolean z27 = (i7 & 1073741824) != 0 ? templateImageItem.behindTime : z5;
        ImageContentType imageContentType3 = (i7 & Integer.MIN_VALUE) != 0 ? templateImageItem.contentType : imageContentType;
        boolean z28 = (i8 & 1) != 0 ? templateImageItem.locked : z6;
        boolean z29 = (i8 & 2) != 0 ? templateImageItem.edgeLimit : z7;
        boolean z30 = (i8 & 4) != 0 ? templateImageItem.cutoutEnabled : z8;
        float f15 = (i8 & 8) != 0 ? templateImageItem.contentScale : f;
        float f16 = (i8 & 16) != 0 ? templateImageItem.contentTranslateX : f2;
        float f17 = (i8 & 32) != 0 ? templateImageItem.contentTranslateY : f3;
        int i20 = (i8 & 64) != 0 ? templateImageItem.contentViewWidth : i5;
        int i21 = (i8 & 128) != 0 ? templateImageItem.contentViewHeight : i6;
        String str70 = (i8 & 256) != 0 ? templateImageItem.bgColor : str16;
        MatchedColorInfo matchedColorInfo3 = (i8 & 512) != 0 ? templateImageItem.matched : matchedColorInfo;
        String str71 = (i8 & 1024) != 0 ? templateImageItem.bgShadeMask : str17;
        boolean z31 = (i8 & 2048) != 0 ? templateImageItem.bgShadeNotTint : z9;
        String str72 = (i8 & 4096) != 0 ? templateImageItem.dofBitmapPath : str18;
        String str73 = (i8 & 8192) != 0 ? templateImageItem.dofMaskPath : str19;
        long j3 = (i8 & 16384) != 0 ? templateImageItem.editVersion : j;
        Bitmap bitmap23 = (i8 & 32768) != 0 ? templateImageItem.dofBitmap : bitmap7;
        TemplateSlotMediaType templateSlotMediaType3 = (i8 & 65536) != 0 ? templateImageItem.mediaType : templateSlotMediaType;
        Bitmap bitmap24 = bitmap23;
        String str74 = (i8 & 131072) != 0 ? templateImageItem.videoMaskUri : str20;
        String str75 = (i8 & 262144) != 0 ? templateImageItem.videoStrokeMaskUri : str21;
        String str76 = (i8 & 524288) != 0 ? templateImageItem.videoFusedUri : str22;
        String str77 = (i8 & 1048576) != 0 ? templateImageItem.videoFusionModeName : str23;
        float f18 = (i8 & 2097152) != 0 ? templateImageItem.textureWindowVisibleW : f4;
        float f19 = (i8 & 4194304) != 0 ? templateImageItem.textureWindowVisibleH : f5;
        float f20 = (i8 & 8388608) != 0 ? templateImageItem.textureWindowPanX : f6;
        float f21 = (i8 & 16777216) != 0 ? templateImageItem.textureWindowPanY : f7;
        String str78 = (i8 & 33554432) != 0 ? templateImageItem.videoContentKey : str24;
        boolean z32 = (i8 & 67108864) != 0 ? templateImageItem.videoDof : z10;
        boolean z33 = (i8 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? templateImageItem.frameSplit : z11;
        TemplateStrokeParams templateStrokeParams3 = (i8 & 268435456) != 0 ? templateImageItem.strokeParams : templateStrokeParams;
        String str79 = (i8 & 536870912) != 0 ? templateImageItem.borderDofBitmapPath : str25;
        String str80 = (i8 & 1073741824) != 0 ? templateImageItem.strokeCoverImagePath : str26;
        String str81 = (i8 & Integer.MIN_VALUE) != 0 ? templateImageItem.strokeBlackSourceVideoPath : str27;
        Bitmap bitmap25 = (i9 & 1) != 0 ? templateImageItem.borderDofBitmap : bitmap8;
        if ((i9 & 2) != 0) {
            bitmap9 = bitmap25;
            list2 = templateImageItem.guideLines;
            str29 = str75;
            str30 = str76;
            str31 = str77;
            f8 = f18;
            f9 = f19;
            f10 = f20;
            f11 = f21;
            str32 = str78;
            z12 = z32;
            z13 = z33;
            templateStrokeParams2 = templateStrokeParams3;
            str33 = str79;
            str34 = str80;
            str35 = str81;
            templateSlotMediaType2 = templateSlotMediaType3;
            f13 = f16;
            f14 = f17;
            i10 = i20;
            i11 = i21;
            str36 = str70;
            matchedColorInfo2 = matchedColorInfo3;
            str37 = str71;
            z14 = z31;
            str38 = str72;
            str39 = str73;
            j2 = j3;
            bitmap10 = bitmap24;
            str28 = str74;
            str41 = str66;
            str42 = str67;
            z15 = z23;
            str43 = str68;
            str44 = str69;
            z16 = z24;
            z17 = z25;
            z18 = z26;
            z19 = z27;
            imageContentType2 = imageContentType3;
            z20 = z28;
            z21 = z29;
            z22 = z30;
            f12 = f15;
            i12 = i16;
            bitmap12 = bitmap18;
            bitmap13 = bitmap19;
            bitmap14 = bitmap20;
            bitmap15 = bitmap21;
            bitmap16 = bitmap22;
            frontBgStatus2 = frontBgStatus3;
            i13 = i17;
            i14 = i18;
            i15 = i19;
            str45 = str62;
            str46 = str63;
            str47 = str64;
            str40 = str65;
            str48 = str55;
            str49 = str56;
            str50 = str57;
            str51 = str58;
            str52 = str59;
            str53 = str60;
            bitmap11 = bitmap17;
        } else {
            list2 = list;
            bitmap9 = bitmap25;
            str28 = str74;
            str29 = str75;
            str30 = str76;
            str31 = str77;
            f8 = f18;
            f9 = f19;
            f10 = f20;
            f11 = f21;
            str32 = str78;
            z12 = z32;
            z13 = z33;
            templateStrokeParams2 = templateStrokeParams3;
            str33 = str79;
            str34 = str80;
            str35 = str81;
            templateSlotMediaType2 = templateSlotMediaType3;
            f12 = f15;
            f13 = f16;
            f14 = f17;
            i10 = i20;
            i11 = i21;
            str36 = str70;
            matchedColorInfo2 = matchedColorInfo3;
            str37 = str71;
            z14 = z31;
            str38 = str72;
            str39 = str73;
            j2 = j3;
            bitmap10 = bitmap24;
            str40 = str65;
            str41 = str66;
            str42 = str67;
            z15 = z23;
            str43 = str68;
            str44 = str69;
            z16 = z24;
            z17 = z25;
            z18 = z26;
            z19 = z27;
            imageContentType2 = imageContentType3;
            z20 = z28;
            z21 = z29;
            z22 = z30;
            i12 = i16;
            bitmap11 = bitmap17;
            bitmap12 = bitmap18;
            bitmap13 = bitmap19;
            bitmap14 = bitmap20;
            bitmap15 = bitmap21;
            bitmap16 = bitmap22;
            frontBgStatus2 = frontBgStatus3;
            i13 = i17;
            i14 = i18;
            i15 = i19;
            str45 = str62;
            str46 = str63;
            str47 = str64;
            str48 = str55;
            str49 = str56;
            str50 = str57;
            str51 = str58;
            str52 = str59;
            str53 = str60;
        }
        return templateImageItem.copy(str61, str48, str49, str50, str51, str52, str53, bitmap11, bitmap12, bitmap13, bitmap14, bitmap15, bitmap16, frontBgStatus2, i12, i13, i14, i15, str45, str46, str47, str40, str41, str42, z15, str43, str44, z16, z17, z18, z19, imageContentType2, z20, z21, z22, f12, f13, f14, i10, i11, str36, matchedColorInfo2, str37, z14, str38, str39, j2, bitmap10, templateSlotMediaType2, str28, str29, str30, str31, f8, f9, f10, f11, str32, z12, z13, templateStrokeParams2, str33, str34, str35, bitmap9, list2);
    }

    public static /* synthetic */ TemplateImageItem forRepickedMedia$default(TemplateImageItem templateImageItem, Uri uri, TemplateSlotMediaType templateSlotMediaType, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            templateSlotMediaType = TemplateSlotMediaType.IMAGE;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return templateImageItem.forRepickedMedia(uri, templateSlotMediaType, z);
    }

    public static /* synthetic */ void getBgMask$annotations() {
    }

    public static /* synthetic */ void getBorder$annotations() {
    }

    public static /* synthetic */ void getBorderDofBitmap$annotations() {
    }

    public static /* synthetic */ void getDofBitmap$annotations() {
    }

    public static /* synthetic */ void getFgMask$annotations() {
    }

    public static /* synthetic */ void getMaskPath$annotations() {
    }

    public static /* synthetic */ void getOrigin$annotations() {
    }

    public static /* synthetic */ void getVideoFgMask$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateImageItem validBitmap$default(TemplateImageItem templateImageItem, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.ptm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TemplateImageItem.validBitmap$lambda$0((String) obj2);
                }
            };
        }
        return templateImageItem.validBitmap(function1);
    }

    private static final boolean validBitmap$isValid(Bitmap bitmap) {
        return bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap validBitmap$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ln1.b(it);
    }

    private static final Bitmap validBitmap$load(Function1<? super String, Bitmap> function1, String str) {
        if (str != null) {
            if (StringsKt.isBlank(str) || !new File(str).isFile()) {
                str = null;
            }
            if (str != null) {
                return function1.invoke(str);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getBgPath() {
        return this.bgPath;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Bitmap getBgMask() {
        return this.bgMask;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Bitmap getFgMask() {
        return this.fgMask;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Bitmap getVideoFgMask() {
        return this.videoFgMask;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Bitmap getBorder() {
        return this.border;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final FrontBgStatus getFgStatus() {
        return this.fgStatus;
    }

    /* renamed from: component15, reason: from getter */
    public final int getPositionX() {
        return this.positionX;
    }

    /* renamed from: component16, reason: from getter */
    public final int getPositionY() {
        return this.positionY;
    }

    /* renamed from: component17, reason: from getter */
    public final int getWidthPx() {
        return this.widthPx;
    }

    /* renamed from: component18, reason: from getter */
    public final int getHeightPx() {
        return this.heightPx;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getFgPath() {
        return this.fgPath;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final String getSourceUri() {
        return this.sourceUri;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component25, reason: from getter */
    public final boolean getMotionEnabled() {
        return this.motionEnabled;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final String getPresetImagePath() {
        return this.presetImagePath;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final String getUserImagePath() {
        return this.userImagePath;
    }

    /* renamed from: component28, reason: from getter */
    public final boolean getUserImageReplaced() {
        return this.userImageReplaced;
    }

    /* renamed from: component29, reason: from getter */
    public final boolean getDofEnabled() {
        return this.dofEnabled;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getOverlayMaskPath() {
        return this.overlayMaskPath;
    }

    /* renamed from: component30, reason: from getter */
    public final boolean getPenetrationEnabled() {
        return this.penetrationEnabled;
    }

    /* renamed from: component31, reason: from getter */
    public final boolean getBehindTime() {
        return this.behindTime;
    }

    @NotNull
    /* renamed from: component32, reason: from getter */
    public final ImageContentType getContentType() {
        return this.contentType;
    }

    /* renamed from: component33, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    /* renamed from: component34, reason: from getter */
    public final boolean getEdgeLimit() {
        return this.edgeLimit;
    }

    /* renamed from: component35, reason: from getter */
    public final boolean getCutoutEnabled() {
        return this.cutoutEnabled;
    }

    /* renamed from: component36, reason: from getter */
    public final float getContentScale() {
        return this.contentScale;
    }

    /* renamed from: component37, reason: from getter */
    public final float getContentTranslateX() {
        return this.contentTranslateX;
    }

    /* renamed from: component38, reason: from getter */
    public final float getContentTranslateY() {
        return this.contentTranslateY;
    }

    /* renamed from: component39, reason: from getter */
    public final int getContentViewWidth() {
        return this.contentViewWidth;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getBgMaskPath() {
        return this.bgMaskPath;
    }

    /* renamed from: component40, reason: from getter */
    public final int getContentViewHeight() {
        return this.contentViewHeight;
    }

    @Nullable
    /* renamed from: component41, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    @Nullable
    /* renamed from: component42, reason: from getter */
    public final MatchedColorInfo getMatched() {
        return this.matched;
    }

    @Nullable
    /* renamed from: component43, reason: from getter */
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    /* renamed from: component44, reason: from getter */
    public final boolean getBgShadeNotTint() {
        return this.bgShadeNotTint;
    }

    @Nullable
    /* renamed from: component45, reason: from getter */
    public final String getDofBitmapPath() {
        return this.dofBitmapPath;
    }

    @Nullable
    /* renamed from: component46, reason: from getter */
    public final String getDofMaskPath() {
        return this.dofMaskPath;
    }

    /* renamed from: component47, reason: from getter */
    public final long getEditVersion() {
        return this.editVersion;
    }

    @Nullable
    /* renamed from: component48, reason: from getter */
    public final Bitmap getDofBitmap() {
        return this.dofBitmap;
    }

    @NotNull
    /* renamed from: component49, reason: from getter */
    public final TemplateSlotMediaType getMediaType() {
        return this.mediaType;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getFgMaskPath() {
        return this.fgMaskPath;
    }

    @Nullable
    /* renamed from: component50, reason: from getter */
    public final String getVideoMaskUri() {
        return this.videoMaskUri;
    }

    @Nullable
    /* renamed from: component51, reason: from getter */
    public final String getVideoStrokeMaskUri() {
        return this.videoStrokeMaskUri;
    }

    @Nullable
    /* renamed from: component52, reason: from getter */
    public final String getVideoFusedUri() {
        return this.videoFusedUri;
    }

    @Nullable
    /* renamed from: component53, reason: from getter */
    public final String getVideoFusionModeName() {
        return this.videoFusionModeName;
    }

    /* renamed from: component54, reason: from getter */
    public final float getTextureWindowVisibleW() {
        return this.textureWindowVisibleW;
    }

    /* renamed from: component55, reason: from getter */
    public final float getTextureWindowVisibleH() {
        return this.textureWindowVisibleH;
    }

    /* renamed from: component56, reason: from getter */
    public final float getTextureWindowPanX() {
        return this.textureWindowPanX;
    }

    /* renamed from: component57, reason: from getter */
    public final float getTextureWindowPanY() {
        return this.textureWindowPanY;
    }

    @Nullable
    /* renamed from: component58, reason: from getter */
    public final String getVideoContentKey() {
        return this.videoContentKey;
    }

    /* renamed from: component59, reason: from getter */
    public final boolean getVideoDof() {
        return this.videoDof;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getVideoFgMaskPath() {
        return this.videoFgMaskPath;
    }

    /* renamed from: component60, reason: from getter */
    public final boolean getFrameSplit() {
        return this.frameSplit;
    }

    @NotNull
    /* renamed from: component61, reason: from getter */
    public final TemplateStrokeParams getStrokeParams() {
        return this.strokeParams;
    }

    @Nullable
    /* renamed from: component62, reason: from getter */
    public final String getBorderDofBitmapPath() {
        return this.borderDofBitmapPath;
    }

    @Nullable
    /* renamed from: component63, reason: from getter */
    public final String getStrokeCoverImagePath() {
        return this.strokeCoverImagePath;
    }

    @Nullable
    /* renamed from: component64, reason: from getter */
    public final String getStrokeBlackSourceVideoPath() {
        return this.strokeBlackSourceVideoPath;
    }

    @Nullable
    /* renamed from: component65, reason: from getter */
    public final Bitmap getBorderDofBitmap() {
        return this.borderDofBitmap;
    }

    @NotNull
    public final List<TemplateGuideLine> component66() {
        return this.guideLines;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getBorderPath() {
        return this.borderPath;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Bitmap getMaskPath() {
        return this.maskPath;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Bitmap getOrigin() {
        return this.origin;
    }

    @NotNull
    public final TemplateImageItem copy(@Nullable String bgPath, @Nullable String fgPath, @Nullable String overlayMaskPath, @Nullable String bgMaskPath, @Nullable String fgMaskPath, @Nullable String videoFgMaskPath, @Nullable String borderPath, @Nullable Bitmap maskPath, @Nullable Bitmap origin, @Nullable Bitmap bgMask, @Nullable Bitmap fgMask, @Nullable Bitmap videoFgMask, @Nullable Bitmap border, @NotNull FrontBgStatus fgStatus, int positionX, int positionY, int widthPx, int heightPx, @Nullable String widgetId, @Nullable String relatedId, @Nullable String dataSourceId, @Nullable String text, @Nullable String sourceUri, @Nullable String cover, boolean motionEnabled, @Nullable String presetImagePath, @Nullable String userImagePath, boolean userImageReplaced, boolean dofEnabled, boolean penetrationEnabled, boolean behindTime, @NotNull ImageContentType contentType, boolean locked, boolean edgeLimit, boolean cutoutEnabled, float contentScale, float contentTranslateX, float contentTranslateY, int contentViewWidth, int contentViewHeight, @Nullable String bgColor, @Nullable MatchedColorInfo matched, @Nullable String bgShadeMask, boolean bgShadeNotTint, @Nullable String dofBitmapPath, @Nullable String dofMaskPath, long editVersion, @Nullable Bitmap dofBitmap, @NotNull TemplateSlotMediaType mediaType, @Nullable String videoMaskUri, @Nullable String videoStrokeMaskUri, @Nullable String videoFusedUri, @Nullable String videoFusionModeName, float textureWindowVisibleW, float textureWindowVisibleH, float textureWindowPanX, float textureWindowPanY, @Nullable String videoContentKey, boolean videoDof, boolean frameSplit, @NotNull TemplateStrokeParams strokeParams, @Nullable String borderDofBitmapPath, @Nullable String strokeCoverImagePath, @Nullable String strokeBlackSourceVideoPath, @Nullable Bitmap borderDofBitmap, @NotNull List<TemplateGuideLine> guideLines) {
        Intrinsics.checkNotNullParameter(fgStatus, "fgStatus");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        return new TemplateImageItem(bgPath, fgPath, overlayMaskPath, bgMaskPath, fgMaskPath, videoFgMaskPath, borderPath, maskPath, origin, bgMask, fgMask, videoFgMask, border, fgStatus, positionX, positionY, widthPx, heightPx, widgetId, relatedId, dataSourceId, text, sourceUri, cover, motionEnabled, presetImagePath, userImagePath, userImageReplaced, dofEnabled, penetrationEnabled, behindTime, contentType, locked, edgeLimit, cutoutEnabled, contentScale, contentTranslateX, contentTranslateY, contentViewWidth, contentViewHeight, bgColor, matched, bgShadeMask, bgShadeNotTint, dofBitmapPath, dofMaskPath, editVersion, dofBitmap, mediaType, videoMaskUri, videoStrokeMaskUri, videoFusedUri, videoFusionModeName, textureWindowVisibleW, textureWindowVisibleH, textureWindowPanX, textureWindowPanY, videoContentKey, videoDof, frameSplit, strokeParams, borderDofBitmapPath, strokeCoverImagePath, strokeBlackSourceVideoPath, borderDofBitmap, guideLines);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateImageItem)) {
            return false;
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) other;
        return Intrinsics.areEqual(this.bgPath, templateImageItem.bgPath) && Intrinsics.areEqual(this.fgPath, templateImageItem.fgPath) && Intrinsics.areEqual(this.overlayMaskPath, templateImageItem.overlayMaskPath) && Intrinsics.areEqual(this.bgMaskPath, templateImageItem.bgMaskPath) && Intrinsics.areEqual(this.fgMaskPath, templateImageItem.fgMaskPath) && Intrinsics.areEqual(this.videoFgMaskPath, templateImageItem.videoFgMaskPath) && Intrinsics.areEqual(this.borderPath, templateImageItem.borderPath) && Intrinsics.areEqual(this.maskPath, templateImageItem.maskPath) && Intrinsics.areEqual(this.origin, templateImageItem.origin) && Intrinsics.areEqual(this.bgMask, templateImageItem.bgMask) && Intrinsics.areEqual(this.fgMask, templateImageItem.fgMask) && Intrinsics.areEqual(this.videoFgMask, templateImageItem.videoFgMask) && Intrinsics.areEqual(this.border, templateImageItem.border) && this.fgStatus == templateImageItem.fgStatus && this.positionX == templateImageItem.positionX && this.positionY == templateImageItem.positionY && this.widthPx == templateImageItem.widthPx && this.heightPx == templateImageItem.heightPx && Intrinsics.areEqual(this.widgetId, templateImageItem.widgetId) && Intrinsics.areEqual(this.relatedId, templateImageItem.relatedId) && Intrinsics.areEqual(this.dataSourceId, templateImageItem.dataSourceId) && Intrinsics.areEqual(this.text, templateImageItem.text) && Intrinsics.areEqual(this.sourceUri, templateImageItem.sourceUri) && Intrinsics.areEqual(this.cover, templateImageItem.cover) && this.motionEnabled == templateImageItem.motionEnabled && Intrinsics.areEqual(this.presetImagePath, templateImageItem.presetImagePath) && Intrinsics.areEqual(this.userImagePath, templateImageItem.userImagePath) && this.userImageReplaced == templateImageItem.userImageReplaced && this.dofEnabled == templateImageItem.dofEnabled && this.penetrationEnabled == templateImageItem.penetrationEnabled && this.behindTime == templateImageItem.behindTime && this.contentType == templateImageItem.contentType && this.locked == templateImageItem.locked && this.edgeLimit == templateImageItem.edgeLimit && this.cutoutEnabled == templateImageItem.cutoutEnabled && Float.compare(this.contentScale, templateImageItem.contentScale) == 0 && Float.compare(this.contentTranslateX, templateImageItem.contentTranslateX) == 0 && Float.compare(this.contentTranslateY, templateImageItem.contentTranslateY) == 0 && this.contentViewWidth == templateImageItem.contentViewWidth && this.contentViewHeight == templateImageItem.contentViewHeight && Intrinsics.areEqual(this.bgColor, templateImageItem.bgColor) && Intrinsics.areEqual(this.matched, templateImageItem.matched) && Intrinsics.areEqual(this.bgShadeMask, templateImageItem.bgShadeMask) && this.bgShadeNotTint == templateImageItem.bgShadeNotTint && Intrinsics.areEqual(this.dofBitmapPath, templateImageItem.dofBitmapPath) && Intrinsics.areEqual(this.dofMaskPath, templateImageItem.dofMaskPath) && this.editVersion == templateImageItem.editVersion && Intrinsics.areEqual(this.dofBitmap, templateImageItem.dofBitmap) && this.mediaType == templateImageItem.mediaType && Intrinsics.areEqual(this.videoMaskUri, templateImageItem.videoMaskUri) && Intrinsics.areEqual(this.videoStrokeMaskUri, templateImageItem.videoStrokeMaskUri) && Intrinsics.areEqual(this.videoFusedUri, templateImageItem.videoFusedUri) && Intrinsics.areEqual(this.videoFusionModeName, templateImageItem.videoFusionModeName) && Float.compare(this.textureWindowVisibleW, templateImageItem.textureWindowVisibleW) == 0 && Float.compare(this.textureWindowVisibleH, templateImageItem.textureWindowVisibleH) == 0 && Float.compare(this.textureWindowPanX, templateImageItem.textureWindowPanX) == 0 && Float.compare(this.textureWindowPanY, templateImageItem.textureWindowPanY) == 0 && Intrinsics.areEqual(this.videoContentKey, templateImageItem.videoContentKey) && this.videoDof == templateImageItem.videoDof && this.frameSplit == templateImageItem.frameSplit && Intrinsics.areEqual(this.strokeParams, templateImageItem.strokeParams) && Intrinsics.areEqual(this.borderDofBitmapPath, templateImageItem.borderDofBitmapPath) && Intrinsics.areEqual(this.strokeCoverImagePath, templateImageItem.strokeCoverImagePath) && Intrinsics.areEqual(this.strokeBlackSourceVideoPath, templateImageItem.strokeBlackSourceVideoPath) && Intrinsics.areEqual(this.borderDofBitmap, templateImageItem.borderDofBitmap) && Intrinsics.areEqual(this.guideLines, templateImageItem.guideLines);
    }

    @NotNull
    public final TemplateImageItem forRepickedMedia(@NotNull Uri pickUri, @NotNull TemplateSlotMediaType mediaType, boolean motionEnabled) {
        Intrinsics.checkNotNullParameter(pickUri, "pickUri");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        String str = this.widgetId;
        String str2 = this.relatedId;
        String str3 = this.dataSourceId;
        String string = pickUri.toString();
        String str4 = this.presetImagePath;
        String str5 = this.bgShadeMask;
        boolean z = this.bgShadeNotTint;
        String str6 = this.overlayMaskPath;
        String str7 = this.bgMaskPath;
        String str8 = this.fgMaskPath;
        String str9 = this.videoFgMaskPath;
        String str10 = this.borderPath;
        Bitmap bitmap = this.maskPath;
        Bitmap bitmap2 = this.bgMask;
        Bitmap bitmap3 = this.fgMask;
        Bitmap bitmap4 = this.videoFgMask;
        Bitmap bitmap5 = this.border;
        boolean z2 = this.penetrationEnabled;
        boolean z3 = this.behindTime;
        ImageContentType imageContentType = this.contentType;
        boolean z4 = this.locked;
        boolean z5 = this.edgeLimit;
        boolean z6 = isCoop() ? this.dofEnabled : mediaType == TemplateSlotMediaType.IMAGE;
        return rtm.d(new TemplateImageItem(null, null, str6, str7, str8, str9, str10, bitmap, null, bitmap2, bitmap3, bitmap4, bitmap5, null, this.positionX, this.positionY, this.widthPx, this.heightPx, str, str2, str3, null, string, null, motionEnabled, str4, null, true, z6, z2, z3, imageContentType, z4, z5, false, 0.0f, 0.0f, 0.0f, this.contentViewWidth, this.contentViewHeight, null, this.matched, str5, z, null, null, 0L, null, mediaType, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, this.videoDof, this.frameSplit, new TemplateStrokeParams(false, 0, 0.0f, 0.0f, 0, 0, 63, null), null, null, null, null, this.guideLines, 2105344, 31473664, 0, null));
    }

    public final boolean getBehindTime() {
        return this.behindTime;
    }

    @Nullable
    public final String getBgColor() {
        return this.bgColor;
    }

    @Nullable
    public final Bitmap getBgMask() {
        return this.bgMask;
    }

    @Nullable
    public final String getBgMaskPath() {
        return this.bgMaskPath;
    }

    @Nullable
    public final String getBgPath() {
        return this.bgPath;
    }

    @Nullable
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    public final boolean getBgShadeNotTint() {
        return this.bgShadeNotTint;
    }

    @Nullable
    public final Bitmap getBorder() {
        return this.border;
    }

    @Nullable
    public final Bitmap getBorderDofBitmap() {
        return this.borderDofBitmap;
    }

    @Nullable
    public final String getBorderDofBitmapPath() {
        return this.borderDofBitmapPath;
    }

    @Nullable
    public final String getBorderPath() {
        return this.borderPath;
    }

    public final float getContentScale() {
        return this.contentScale;
    }

    public final float getContentTranslateX() {
        return this.contentTranslateX;
    }

    public final float getContentTranslateY() {
        return this.contentTranslateY;
    }

    @NotNull
    public final ImageContentType getContentType() {
        return this.contentType;
    }

    public final int getContentViewHeight() {
        return this.contentViewHeight;
    }

    public final int getContentViewWidth() {
        return this.contentViewWidth;
    }

    @Nullable
    public final String getCover() {
        return this.cover;
    }

    public final boolean getCutoutEnabled() {
        return this.cutoutEnabled;
    }

    @Nullable
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    @Nullable
    public final Bitmap getDofBitmap() {
        return this.dofBitmap;
    }

    @Nullable
    public final String getDofBitmapPath() {
        return this.dofBitmapPath;
    }

    public final boolean getDofEnabled() {
        return this.dofEnabled;
    }

    @Nullable
    public final String getDofMaskPath() {
        return this.dofMaskPath;
    }

    public final boolean getEdgeLimit() {
        return this.edgeLimit;
    }

    public final long getEditVersion() {
        return this.editVersion;
    }

    @Nullable
    public final Bitmap getFgMask() {
        return this.fgMask;
    }

    @Nullable
    public final String getFgMaskPath() {
        return this.fgMaskPath;
    }

    @Nullable
    public final String getFgPath() {
        return this.fgPath;
    }

    @NotNull
    public final FrontBgStatus getFgStatus() {
        return this.fgStatus;
    }

    public final boolean getFrameSplit() {
        return this.frameSplit;
    }

    @NotNull
    public final List<TemplateGuideLine> getGuideLines() {
        return this.guideLines;
    }

    public final boolean getHasContentTransform() {
        return !isUninitializedContentTransform();
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    @Nullable
    public final Bitmap getMaskPath() {
        return this.maskPath;
    }

    @Nullable
    public final MatchedColorInfo getMatched() {
        return this.matched;
    }

    @NotNull
    public final MatchedColorInfo getMatchedColors() {
        MatchedColorInfo matchedColorInfo = this.matched;
        if (matchedColorInfo == null) {
            matchedColorInfo = new MatchedColorInfo(null, null, null, 7, null);
        }
        return matchedColorInfo.withPrimaryBgFallback(this.bgColor);
    }

    @NotNull
    public final TemplateSlotMediaType getMediaType() {
        return this.mediaType;
    }

    public final boolean getMotionEnabled() {
        return this.motionEnabled;
    }

    @Nullable
    public final Bitmap getOrigin() {
        return this.origin;
    }

    @Nullable
    public final String getOverlayMaskPath() {
        return this.overlayMaskPath;
    }

    public final boolean getPenetrationEnabled() {
        return this.penetrationEnabled;
    }

    public final int getPositionX() {
        return this.positionX;
    }

    public final int getPositionY() {
        return this.positionY;
    }

    @Nullable
    public final String getPresetImagePath() {
        return this.presetImagePath;
    }

    @Nullable
    public final String getRelatedId() {
        return this.relatedId;
    }

    @Nullable
    public final String getSourceUri() {
        return this.sourceUri;
    }

    @Nullable
    public final String getStrokeBlackSourceVideoPath() {
        return this.strokeBlackSourceVideoPath;
    }

    @Nullable
    public final String getStrokeCoverImagePath() {
        return this.strokeCoverImagePath;
    }

    @NotNull
    public final TemplateStrokeParams getStrokeParams() {
        return this.strokeParams;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final float getTextureWindowPanX() {
        return this.textureWindowPanX;
    }

    public final float getTextureWindowPanY() {
        return this.textureWindowPanY;
    }

    public final float getTextureWindowVisibleH() {
        return this.textureWindowVisibleH;
    }

    public final float getTextureWindowVisibleW() {
        return this.textureWindowVisibleW;
    }

    @Nullable
    public final String getUserImagePath() {
        return this.userImagePath;
    }

    public final boolean getUserImageReplaced() {
        return this.userImageReplaced;
    }

    @Nullable
    public final String getVideoContentKey() {
        return this.videoContentKey;
    }

    public final boolean getVideoDof() {
        return this.videoDof;
    }

    @Nullable
    public final Bitmap getVideoFgMask() {
        return this.videoFgMask;
    }

    @Nullable
    public final String getVideoFgMaskPath() {
        return this.videoFgMaskPath;
    }

    @Nullable
    public final String getVideoFusedUri() {
        return this.videoFusedUri;
    }

    @Nullable
    public final String getVideoFusionModeName() {
        return this.videoFusionModeName;
    }

    @Nullable
    public final String getVideoMaskUri() {
        return this.videoMaskUri;
    }

    @Nullable
    public final String getVideoStrokeMaskUri() {
        return this.videoStrokeMaskUri;
    }

    @Nullable
    public final String getWidgetId() {
        return this.widgetId;
    }

    public final int getWidthPx() {
        return this.widthPx;
    }

    public int hashCode() {
        String str = this.bgPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fgPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.overlayMaskPath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgMaskPath;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fgMaskPath;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.videoFgMaskPath;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.borderPath;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Bitmap bitmap = this.maskPath;
        int iHashCode8 = (iHashCode7 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.origin;
        int iHashCode9 = (iHashCode8 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.bgMask;
        int iHashCode10 = (iHashCode9 + (bitmap3 == null ? 0 : bitmap3.hashCode())) * 31;
        Bitmap bitmap4 = this.fgMask;
        int iHashCode11 = (iHashCode10 + (bitmap4 == null ? 0 : bitmap4.hashCode())) * 31;
        Bitmap bitmap5 = this.videoFgMask;
        int iHashCode12 = (iHashCode11 + (bitmap5 == null ? 0 : bitmap5.hashCode())) * 31;
        Bitmap bitmap6 = this.border;
        int iHashCode13 = (((((((((((iHashCode12 + (bitmap6 == null ? 0 : bitmap6.hashCode())) * 31) + this.fgStatus.hashCode()) * 31) + Integer.hashCode(this.positionX)) * 31) + Integer.hashCode(this.positionY)) * 31) + Integer.hashCode(this.widthPx)) * 31) + Integer.hashCode(this.heightPx)) * 31;
        String str8 = this.widgetId;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.relatedId;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dataSourceId;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.text;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.sourceUri;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.cover;
        int iHashCode19 = (((iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31) + Boolean.hashCode(this.motionEnabled)) * 31;
        String str14 = this.presetImagePath;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.userImagePath;
        int iHashCode21 = (((((((((((((((((((((((((((iHashCode20 + (str15 == null ? 0 : str15.hashCode())) * 31) + Boolean.hashCode(this.userImageReplaced)) * 31) + Boolean.hashCode(this.dofEnabled)) * 31) + Boolean.hashCode(this.penetrationEnabled)) * 31) + Boolean.hashCode(this.behindTime)) * 31) + this.contentType.hashCode()) * 31) + Boolean.hashCode(this.locked)) * 31) + Boolean.hashCode(this.edgeLimit)) * 31) + Boolean.hashCode(this.cutoutEnabled)) * 31) + Float.hashCode(this.contentScale)) * 31) + Float.hashCode(this.contentTranslateX)) * 31) + Float.hashCode(this.contentTranslateY)) * 31) + Integer.hashCode(this.contentViewWidth)) * 31) + Integer.hashCode(this.contentViewHeight)) * 31;
        String str16 = this.bgColor;
        int iHashCode22 = (iHashCode21 + (str16 == null ? 0 : str16.hashCode())) * 31;
        MatchedColorInfo matchedColorInfo = this.matched;
        int iHashCode23 = (iHashCode22 + (matchedColorInfo == null ? 0 : matchedColorInfo.hashCode())) * 31;
        String str17 = this.bgShadeMask;
        int iHashCode24 = (((iHashCode23 + (str17 == null ? 0 : str17.hashCode())) * 31) + Boolean.hashCode(this.bgShadeNotTint)) * 31;
        String str18 = this.dofBitmapPath;
        int iHashCode25 = (iHashCode24 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.dofMaskPath;
        int iHashCode26 = (((iHashCode25 + (str19 == null ? 0 : str19.hashCode())) * 31) + Long.hashCode(this.editVersion)) * 31;
        Bitmap bitmap7 = this.dofBitmap;
        int iHashCode27 = (((iHashCode26 + (bitmap7 == null ? 0 : bitmap7.hashCode())) * 31) + this.mediaType.hashCode()) * 31;
        String str20 = this.videoMaskUri;
        int iHashCode28 = (iHashCode27 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.videoStrokeMaskUri;
        int iHashCode29 = (iHashCode28 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.videoFusedUri;
        int iHashCode30 = (iHashCode29 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.videoFusionModeName;
        int iHashCode31 = (((((((((iHashCode30 + (str23 == null ? 0 : str23.hashCode())) * 31) + Float.hashCode(this.textureWindowVisibleW)) * 31) + Float.hashCode(this.textureWindowVisibleH)) * 31) + Float.hashCode(this.textureWindowPanX)) * 31) + Float.hashCode(this.textureWindowPanY)) * 31;
        String str24 = this.videoContentKey;
        int iHashCode32 = (((((((iHashCode31 + (str24 == null ? 0 : str24.hashCode())) * 31) + Boolean.hashCode(this.videoDof)) * 31) + Boolean.hashCode(this.frameSplit)) * 31) + this.strokeParams.hashCode()) * 31;
        String str25 = this.borderDofBitmapPath;
        int iHashCode33 = (iHashCode32 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.strokeCoverImagePath;
        int iHashCode34 = (iHashCode33 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.strokeBlackSourceVideoPath;
        int iHashCode35 = (iHashCode34 + (str27 == null ? 0 : str27.hashCode())) * 31;
        Bitmap bitmap8 = this.borderDofBitmap;
        return ((iHashCode35 + (bitmap8 != null ? bitmap8.hashCode() : 0)) * 31) + this.guideLines.hashCode();
    }

    public final boolean isCoop() {
        return this.contentType.isCoop();
    }

    public final boolean isLinkage() {
        return this.contentType.isLinkage();
    }

    public final boolean isMulti() {
        return this.contentType.isMulti();
    }

    public final boolean isSupportDofByMask() {
        return this.fgMask != null || this.bgMask == null;
    }

    public final boolean isUninitializedContentTransform() {
        float f = this.contentScale;
        if (f == 0.0f) {
            return true;
        }
        return this.contentViewWidth <= 0 && f == 1.0f && this.contentTranslateX == 0.0f && this.contentTranslateY == 0.0f;
    }

    public final boolean isVideoSlot() {
        return this.mediaType.isVideoLike() && this.motionEnabled;
    }

    public final boolean isVideoType() {
        return this.mediaType.isVideoLike();
    }

    @Nullable
    public final ic4 readPersistedCropRegion() {
        if (this.textureWindowVisibleW <= 0.0f) {
            return null;
        }
        ic4.User user = new ic4.User(this.textureWindowVisibleW, this.textureWindowVisibleH, this.textureWindowPanX, this.textureWindowPanY);
        return ic4.INSTANCE.b(jc4.a(user)) ? ic4.b.b : user;
    }

    public final void setBgColor(@Nullable String str) {
        this.bgColor = str;
    }

    public final void setBgMask(@Nullable Bitmap bitmap) {
        this.bgMask = bitmap;
    }

    public final void setBorder(@Nullable Bitmap bitmap) {
        this.border = bitmap;
    }

    public final void setBorderDofBitmap(@Nullable Bitmap bitmap) {
        this.borderDofBitmap = bitmap;
    }

    public final void setDofBitmap(@Nullable Bitmap bitmap) {
        this.dofBitmap = bitmap;
    }

    public final void setFgMask(@Nullable Bitmap bitmap) {
        this.fgMask = bitmap;
    }

    public final void setVideoFgMask(@Nullable Bitmap bitmap) {
        this.videoFgMask = bitmap;
    }

    @NotNull
    public String toString() {
        return "TemplateImageItem(bgPath=" + this.bgPath + ", fgPath=" + this.fgPath + ", overlayMaskPath=" + this.overlayMaskPath + ", bgMaskPath=" + this.bgMaskPath + ", fgMaskPath=" + this.fgMaskPath + ", videoFgMaskPath=" + this.videoFgMaskPath + ", borderPath=" + this.borderPath + ", maskPath=" + this.maskPath + ", origin=" + this.origin + ", bgMask=" + this.bgMask + ", fgMask=" + this.fgMask + ", videoFgMask=" + this.videoFgMask + ", border=" + this.border + ", fgStatus=" + this.fgStatus + ", positionX=" + this.positionX + ", positionY=" + this.positionY + ", widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ", widgetId=" + this.widgetId + ", relatedId=" + this.relatedId + ", dataSourceId=" + this.dataSourceId + ", text=" + this.text + ", sourceUri=" + this.sourceUri + ", cover=" + this.cover + ", motionEnabled=" + this.motionEnabled + ", presetImagePath=" + this.presetImagePath + ", userImagePath=" + this.userImagePath + ", userImageReplaced=" + this.userImageReplaced + ", dofEnabled=" + this.dofEnabled + ", penetrationEnabled=" + this.penetrationEnabled + ", behindTime=" + this.behindTime + ", contentType=" + this.contentType + ", locked=" + this.locked + ", edgeLimit=" + this.edgeLimit + ", cutoutEnabled=" + this.cutoutEnabled + ", contentScale=" + this.contentScale + ", contentTranslateX=" + this.contentTranslateX + ", contentTranslateY=" + this.contentTranslateY + ", contentViewWidth=" + this.contentViewWidth + ", contentViewHeight=" + this.contentViewHeight + ", bgColor=" + this.bgColor + ", matched=" + this.matched + ", bgShadeMask=" + this.bgShadeMask + ", bgShadeNotTint=" + this.bgShadeNotTint + ", dofBitmapPath=" + this.dofBitmapPath + ", dofMaskPath=" + this.dofMaskPath + ", editVersion=" + this.editVersion + ", dofBitmap=" + this.dofBitmap + ", mediaType=" + this.mediaType + ", videoMaskUri=" + this.videoMaskUri + ", videoStrokeMaskUri=" + this.videoStrokeMaskUri + ", videoFusedUri=" + this.videoFusedUri + ", videoFusionModeName=" + this.videoFusionModeName + ", textureWindowVisibleW=" + this.textureWindowVisibleW + ", textureWindowVisibleH=" + this.textureWindowVisibleH + ", textureWindowPanX=" + this.textureWindowPanX + ", textureWindowPanY=" + this.textureWindowPanY + ", videoContentKey=" + this.videoContentKey + ", videoDof=" + this.videoDof + ", frameSplit=" + this.frameSplit + ", strokeParams=" + this.strokeParams + ", borderDofBitmapPath=" + this.borderDofBitmapPath + ", strokeCoverImagePath=" + this.strokeCoverImagePath + ", strokeBlackSourceVideoPath=" + this.strokeBlackSourceVideoPath + ", borderDofBitmap=" + this.borderDofBitmap + ", guideLines=" + this.guideLines + ")";
    }

    @NotNull
    public final TemplateImageItem validBitmap(@NotNull Function1<? super String, Bitmap> decode) {
        Intrinsics.checkNotNullParameter(decode, "decode");
        Bitmap bitmapValidBitmap$load = this.origin;
        if (!validBitmap$isValid(bitmapValidBitmap$load)) {
            bitmapValidBitmap$load = null;
        }
        if (bitmapValidBitmap$load == null) {
            if (this.mediaType.isVideoLike()) {
                bitmapValidBitmap$load = validBitmap$load(decode, this.cover);
            } else {
                String str = this.sourceUri;
                if (str == null && (str = this.presetImagePath) == null) {
                    str = this.userImagePath;
                }
                bitmapValidBitmap$load = validBitmap$load(decode, str);
            }
        }
        Bitmap bitmap = bitmapValidBitmap$load;
        Bitmap bitmapValidBitmap$load2 = this.bgMask;
        if (!validBitmap$isValid(bitmapValidBitmap$load2)) {
            bitmapValidBitmap$load2 = null;
        }
        if (bitmapValidBitmap$load2 == null) {
            bitmapValidBitmap$load2 = validBitmap$load(decode, this.bgMaskPath);
        }
        Bitmap bitmap2 = bitmapValidBitmap$load2;
        Bitmap bitmapValidBitmap$load3 = this.fgMask;
        if (!validBitmap$isValid(bitmapValidBitmap$load3)) {
            bitmapValidBitmap$load3 = null;
        }
        if (bitmapValidBitmap$load3 == null) {
            bitmapValidBitmap$load3 = validBitmap$load(decode, this.fgMaskPath);
        }
        Bitmap bitmap3 = bitmapValidBitmap$load3;
        Bitmap bitmapValidBitmap$load4 = this.videoFgMask;
        if (!validBitmap$isValid(bitmapValidBitmap$load4)) {
            bitmapValidBitmap$load4 = null;
        }
        if (bitmapValidBitmap$load4 == null) {
            bitmapValidBitmap$load4 = validBitmap$load(decode, this.videoFgMaskPath);
        }
        Bitmap bitmap4 = bitmapValidBitmap$load4;
        Bitmap bitmapValidBitmap$load5 = this.border;
        if (!validBitmap$isValid(bitmapValidBitmap$load5)) {
            bitmapValidBitmap$load5 = null;
        }
        if (bitmapValidBitmap$load5 == null) {
            bitmapValidBitmap$load5 = validBitmap$load(decode, this.borderPath);
        }
        Bitmap bitmap5 = bitmapValidBitmap$load5;
        Bitmap bitmapValidBitmap$load6 = this.dofBitmap;
        if (!validBitmap$isValid(bitmapValidBitmap$load6)) {
            bitmapValidBitmap$load6 = null;
        }
        if (bitmapValidBitmap$load6 == null) {
            bitmapValidBitmap$load6 = validBitmap$load(decode, this.dofBitmapPath);
        }
        Bitmap bitmap6 = bitmapValidBitmap$load6;
        Bitmap bitmap7 = this.borderDofBitmap;
        Bitmap bitmapValidBitmap$load7 = validBitmap$isValid(bitmap7) ? bitmap7 : null;
        if (bitmapValidBitmap$load7 == null) {
            bitmapValidBitmap$load7 = validBitmap$load(decode, this.borderDofBitmapPath);
        }
        return copy$default(this, null, null, null, null, null, null, null, null, bitmap, bitmap2, bitmap3, bitmap4, bitmap5, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, bitmap6, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, bitmapValidBitmap$load7, null, -7937, -32769, 2, null);
    }

    @NotNull
    public final TemplateImageItem withPersistedCropRegion(@NotNull ic4 region) {
        Intrinsics.checkNotNullParameter(region, "region");
        if (Intrinsics.areEqual(region, ic4.b.b)) {
            return copy$default(this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -31457281, 3, null);
        }
        if (!(region instanceof ic4.User)) {
            throw new NoWhenBranchMatchedException();
        }
        ic4.User user = (ic4.User) region;
        return copy$default(this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, user.getVisibleWidth(), user.getVisibleHeight(), user.getPanX(), user.getPanY(), null, false, false, null, null, null, null, null, null, -1, -31457281, 3, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bgPath);
        dest.writeString(this.fgPath);
        dest.writeString(this.overlayMaskPath);
        dest.writeString(this.bgMaskPath);
        dest.writeString(this.fgMaskPath);
        dest.writeString(this.videoFgMaskPath);
        dest.writeString(this.borderPath);
        dest.writeString(this.fgStatus.name());
        dest.writeInt(this.positionX);
        dest.writeInt(this.positionY);
        dest.writeInt(this.widthPx);
        dest.writeInt(this.heightPx);
        dest.writeString(this.widgetId);
        dest.writeString(this.relatedId);
        dest.writeString(this.dataSourceId);
        dest.writeString(this.text);
        dest.writeString(this.sourceUri);
        dest.writeString(this.cover);
        dest.writeInt(this.motionEnabled ? 1 : 0);
        dest.writeString(this.presetImagePath);
        dest.writeString(this.userImagePath);
        dest.writeInt(this.userImageReplaced ? 1 : 0);
        dest.writeInt(this.dofEnabled ? 1 : 0);
        dest.writeInt(this.penetrationEnabled ? 1 : 0);
        dest.writeInt(this.behindTime ? 1 : 0);
        dest.writeString(this.contentType.name());
        dest.writeInt(this.locked ? 1 : 0);
        dest.writeInt(this.edgeLimit ? 1 : 0);
        dest.writeInt(this.cutoutEnabled ? 1 : 0);
        dest.writeFloat(this.contentScale);
        dest.writeFloat(this.contentTranslateX);
        dest.writeFloat(this.contentTranslateY);
        dest.writeInt(this.contentViewWidth);
        dest.writeInt(this.contentViewHeight);
        dest.writeString(this.bgColor);
        MatchedColorInfo matchedColorInfo = this.matched;
        if (matchedColorInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            matchedColorInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.bgShadeMask);
        dest.writeInt(this.bgShadeNotTint ? 1 : 0);
        dest.writeString(this.dofBitmapPath);
        dest.writeString(this.dofMaskPath);
        dest.writeLong(this.editVersion);
        dest.writeString(this.mediaType.name());
        dest.writeString(this.videoMaskUri);
        dest.writeString(this.videoStrokeMaskUri);
        dest.writeString(this.videoFusedUri);
        dest.writeString(this.videoFusionModeName);
        dest.writeFloat(this.textureWindowVisibleW);
        dest.writeFloat(this.textureWindowVisibleH);
        dest.writeFloat(this.textureWindowPanX);
        dest.writeFloat(this.textureWindowPanY);
        dest.writeString(this.videoContentKey);
        dest.writeInt(this.videoDof ? 1 : 0);
        dest.writeInt(this.frameSplit ? 1 : 0);
        this.strokeParams.writeToParcel(dest, flags);
        dest.writeString(this.borderDofBitmapPath);
        dest.writeString(this.strokeCoverImagePath);
        dest.writeString(this.strokeBlackSourceVideoPath);
        List<TemplateGuideLine> list = this.guideLines;
        dest.writeInt(list.size());
        Iterator<TemplateGuideLine> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public TemplateImageItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3, @Nullable Bitmap bitmap4, @Nullable Bitmap bitmap5, @Nullable Bitmap bitmap6, @NotNull FrontBgStatus fgStatus, int i, int i2, int i3, int i4, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, boolean z, @Nullable String str14, @Nullable String str15, boolean z2, boolean z3, boolean z4, boolean z5, @NotNull ImageContentType contentType, boolean z6, boolean z7, boolean z8, float f, float f2, float f3, int i5, int i6, @Nullable String str16, @Nullable MatchedColorInfo matchedColorInfo, @Nullable String str17, boolean z9, @Nullable String str18, @Nullable String str19, long j, @Nullable Bitmap bitmap7, @NotNull TemplateSlotMediaType mediaType, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, float f4, float f5, float f6, float f7, @Nullable String str24, boolean z10, boolean z11, @NotNull TemplateStrokeParams strokeParams, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable Bitmap bitmap8, @NotNull List<TemplateGuideLine> guideLines) {
        Intrinsics.checkNotNullParameter(fgStatus, "fgStatus");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        this.bgPath = str;
        this.fgPath = str2;
        this.overlayMaskPath = str3;
        this.bgMaskPath = str4;
        this.fgMaskPath = str5;
        this.videoFgMaskPath = str6;
        this.borderPath = str7;
        this.maskPath = bitmap;
        this.origin = bitmap2;
        this.bgMask = bitmap3;
        this.fgMask = bitmap4;
        this.videoFgMask = bitmap5;
        this.border = bitmap6;
        this.fgStatus = fgStatus;
        this.positionX = i;
        this.positionY = i2;
        this.widthPx = i3;
        this.heightPx = i4;
        this.widgetId = str8;
        this.relatedId = str9;
        this.dataSourceId = str10;
        this.text = str11;
        this.sourceUri = str12;
        this.cover = str13;
        this.motionEnabled = z;
        this.presetImagePath = str14;
        this.userImagePath = str15;
        this.userImageReplaced = z2;
        this.dofEnabled = z3;
        this.penetrationEnabled = z4;
        this.behindTime = z5;
        this.contentType = contentType;
        this.locked = z6;
        this.edgeLimit = z7;
        this.cutoutEnabled = z8;
        this.contentScale = f;
        this.contentTranslateX = f2;
        this.contentTranslateY = f3;
        this.contentViewWidth = i5;
        this.contentViewHeight = i6;
        this.bgColor = str16;
        this.matched = matchedColorInfo;
        this.bgShadeMask = str17;
        this.bgShadeNotTint = z9;
        this.dofBitmapPath = str18;
        this.dofMaskPath = str19;
        this.editVersion = j;
        this.dofBitmap = bitmap7;
        this.mediaType = mediaType;
        this.videoMaskUri = str20;
        this.videoStrokeMaskUri = str21;
        this.videoFusedUri = str22;
        this.videoFusionModeName = str23;
        this.textureWindowVisibleW = f4;
        this.textureWindowVisibleH = f5;
        this.textureWindowPanX = f6;
        this.textureWindowPanY = f7;
        this.videoContentKey = str24;
        this.videoDof = z10;
        this.frameSplit = z11;
        this.strokeParams = strokeParams;
        this.borderDofBitmapPath = str25;
        this.strokeCoverImagePath = str26;
        this.strokeBlackSourceVideoPath = str27;
        this.borderDofBitmap = bitmap8;
        this.guideLines = guideLines;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TemplateImageItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, Bitmap bitmap5, Bitmap bitmap6, FrontBgStatus frontBgStatus, int i, int i2, int i3, int i4, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, String str14, String str15, boolean z2, boolean z3, boolean z4, boolean z5, ImageContentType imageContentType, boolean z6, boolean z7, boolean z8, float f, float f2, float f3, int i5, int i6, String str16, MatchedColorInfo matchedColorInfo, String str17, boolean z9, String str18, String str19, long j, Bitmap bitmap7, TemplateSlotMediaType templateSlotMediaType, String str20, String str21, String str22, String str23, float f4, float f5, float f6, float f7, String str24, boolean z10, boolean z11, TemplateStrokeParams templateStrokeParams, String str25, String str26, String str27, Bitmap bitmap8, List list, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        String str28 = (i7 & 1) != 0 ? null : str;
        this(str28, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : str4, (i7 & 16) != 0 ? null : str5, (i7 & 32) != 0 ? null : str6, (i7 & 64) != 0 ? null : str7, (i7 & 128) != 0 ? null : bitmap, (i7 & 256) != 0 ? null : bitmap2, (i7 & 512) != 0 ? null : bitmap3, (i7 & 1024) != 0 ? null : bitmap4, (i7 & 2048) != 0 ? null : bitmap5, (i7 & 4096) != 0 ? null : bitmap6, (i7 & 8192) != 0 ? FrontBgStatus.NOT_ADJUST : frontBgStatus, (i7 & 16384) != 0 ? 0 : i, (i7 & 32768) != 0 ? 0 : i2, (i7 & 65536) != 0 ? DEFAULT_WIDTH : i3, (i7 & 131072) != 0 ? DEFAULT_HEIGHT : i4, (i7 & 262144) != 0 ? null : str8, (i7 & 524288) != 0 ? null : str9, (i7 & 1048576) != 0 ? null : str10, (i7 & 2097152) != 0 ? null : str11, (i7 & 4194304) != 0 ? null : str12, (i7 & 8388608) != 0 ? null : str13, (i7 & 16777216) != 0 ? true : z, (i7 & 33554432) != 0 ? null : str14, (i7 & 67108864) != 0 ? null : str15, (i7 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? false : z2, (i7 & 268435456) != 0 ? false : z3, (i7 & 536870912) != 0 ? true : z4, (i7 & 1073741824) != 0 ? false : z5, (i7 & Integer.MIN_VALUE) != 0 ? ImageContentType.NORMAL : imageContentType, (i8 & 1) != 0 ? false : z6, (i8 & 2) == 0 ? z7 : true, (i8 & 4) != 0 ? false : z8, (i8 & 8) != 0 ? 0.0f : f, (i8 & 16) != 0 ? 0.0f : f2, (i8 & 32) != 0 ? 0.0f : f3, (i8 & 64) != 0 ? 0 : i5, (i8 & 128) != 0 ? 0 : i6, (i8 & 256) != 0 ? null : str16, (i8 & 512) != 0 ? null : matchedColorInfo, (i8 & 1024) != 0 ? null : str17, (i8 & 2048) != 0 ? false : z9, (i8 & 4096) != 0 ? null : str18, (i8 & 8192) != 0 ? null : str19, (i8 & 16384) != 0 ? 0L : j, (i8 & 32768) != 0 ? null : bitmap7, (i8 & 65536) != 0 ? TemplateSlotMediaType.IMAGE : templateSlotMediaType, (i8 & 131072) != 0 ? null : str20, (i8 & 262144) != 0 ? null : str21, (i8 & 524288) != 0 ? null : str22, (i8 & 1048576) != 0 ? null : str23, (i8 & 2097152) != 0 ? 0.0f : f4, (i8 & 4194304) != 0 ? 0.0f : f5, (i8 & 8388608) != 0 ? 0.0f : f6, (i8 & 16777216) == 0 ? f7 : 0.0f, (i8 & 33554432) != 0 ? null : str24, (i8 & 67108864) != 0 ? false : z10, (i8 & C.BUFFER_FLAG_FIRST_SAMPLE) == 0 ? z11 : false, (i8 & 268435456) != 0 ? new TemplateStrokeParams(false, 0, 0.0f, 0.0f, 0, 0, 63, null) : templateStrokeParams, (i8 & 536870912) != 0 ? null : str25, (i8 & 1073741824) != 0 ? null : str26, (i8 & Integer.MIN_VALUE) != 0 ? null : str27, (i9 & 1) != 0 ? null : bitmap8, (i9 & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
