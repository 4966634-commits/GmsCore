package com.heytap.health.video.depth.gl;

import android.opengl.GLES20;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.dwe;
import com.oplus.aiunit.vision.rl5;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.wm5;
import com.oplus.aiunit.vision.xl6;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bf\n\u0002\u0018\u0002\n\u0003\b²\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0003\u0007\u0018\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000eJ%\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\bR\"\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\bR\"\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010\bR\"\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\bR\"\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010\bR\"\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\bR\"\u00101\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\bR\"\u00105\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001a\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u0010\bR\"\u00109\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001a\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\bR\"\u0010=\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001a\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u0010\bR\"\u0010A\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001a\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010\bR\"\u0010E\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\u001a\u001a\u0004\bC\u0010\u001c\"\u0004\bD\u0010\bR\"\u0010H\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001a\u001a\u0004\bF\u0010\u001c\"\u0004\bG\u0010\bR\"\u0010K\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001a\u001a\u0004\bI\u0010\u001c\"\u0004\bJ\u0010\bR\"\u0010N\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u001a\u001a\u0004\b2\u0010\u001c\"\u0004\bM\u0010\bR\"\u0010P\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u001a\u001a\u0004\b.\u0010\u001c\"\u0004\bO\u0010\bR\"\u0010T\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u001a\u001a\u0004\bR\u0010\u001c\"\u0004\bS\u0010\bR\"\u0010W\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010\u001a\u001a\u0004\bU\u0010\u001c\"\u0004\bV\u0010\bR\"\u0010[\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010\u001a\u001a\u0004\bY\u0010\u001c\"\u0004\bZ\u0010\bR\"\u0010]\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u001a\u001a\u0004\bX\u0010\u001c\"\u0004\b\\\u0010\bR\"\u0010`\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010\u001a\u001a\u0004\b^\u0010\u001c\"\u0004\b_\u0010\bR\"\u0010b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010\u001a\u001a\u0004\b6\u0010\u001c\"\u0004\ba\u0010\bR\"\u0010d\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001a\u001a\u0004\b>\u0010\u001c\"\u0004\bc\u0010\bR\"\u0010f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001a\u001a\u0004\b:\u0010\u001c\"\u0004\be\u0010\bR\"\u0010h\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001a\u001a\u0004\bQ\u0010\u001c\"\u0004\bg\u0010\bR\"\u0010k\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u001a\u001a\u0004\bi\u0010\u001c\"\u0004\bj\u0010\bR\"\u0010o\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010\u001a\u001a\u0004\bm\u0010\u001c\"\u0004\bn\u0010\bR\"\u0010s\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010\u001a\u001a\u0004\bq\u0010\u001c\"\u0004\br\u0010\bR\"\u0010v\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001a\u001a\u0004\bt\u0010\u001c\"\u0004\bu\u0010\bR\"\u0010z\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010\u001a\u001a\u0004\bx\u0010\u001c\"\u0004\by\u0010\bR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010{8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R&\u0010\u0086\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010\u001a\u001a\u0005\b\u0084\u0001\u0010\u001c\"\u0005\b\u0085\u0001\u0010\bR&\u0010\u008a\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010\u001a\u001a\u0005\b\u0088\u0001\u0010\u001c\"\u0005\b\u0089\u0001\u0010\bR&\u0010\u008e\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010\u001a\u001a\u0005\b\u008c\u0001\u0010\u001c\"\u0005\b\u008d\u0001\u0010\bR%\u0010\u0091\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010\u001a\u001a\u0005\b\u008f\u0001\u0010\u001c\"\u0005\b\u0090\u0001\u0010\bR&\u0010\u0095\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010\u001a\u001a\u0005\b\u0093\u0001\u0010\u001c\"\u0005\b\u0094\u0001\u0010\bR&\u0010\u0099\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010\u001a\u001a\u0005\b\u0097\u0001\u0010\u001c\"\u0005\b\u0098\u0001\u0010\bR&\u0010\u009d\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010\u001a\u001a\u0005\b\u009b\u0001\u0010\u001c\"\u0005\b\u009c\u0001\u0010\bR&\u0010¡\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010\u001a\u001a\u0005\b\u009f\u0001\u0010\u001c\"\u0005\b \u0001\u0010\bR%\u0010¤\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b%\u0010\u001a\u001a\u0005\b¢\u0001\u0010\u001c\"\u0005\b£\u0001\u0010\bR&\u0010¨\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010\u001a\u001a\u0005\b¦\u0001\u0010\u001c\"\u0005\b§\u0001\u0010\bR%\u0010«\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b~\u0010\u001a\u001a\u0005\b©\u0001\u0010\u001c\"\u0005\bª\u0001\u0010\bR&\u0010¯\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¬\u0001\u0010\u001a\u001a\u0005\b\u00ad\u0001\u0010\u001c\"\u0005\b®\u0001\u0010\bR&\u0010³\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010\u001a\u001a\u0005\b±\u0001\u0010\u001c\"\u0005\b²\u0001\u0010\bR&\u0010·\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010\u001a\u001a\u0005\bµ\u0001\u0010\u001c\"\u0005\b¶\u0001\u0010\bR&\u0010»\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010\u001a\u001a\u0005\b¹\u0001\u0010\u001c\"\u0005\bº\u0001\u0010\bR&\u0010¿\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¼\u0001\u0010\u001a\u001a\u0005\b½\u0001\u0010\u001c\"\u0005\b¾\u0001\u0010\bR&\u0010Ã\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010\u001a\u001a\u0005\bÁ\u0001\u0010\u001c\"\u0005\bÂ\u0001\u0010\bR&\u0010Ç\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÄ\u0001\u0010\u001a\u001a\u0005\bÅ\u0001\u0010\u001c\"\u0005\bÆ\u0001\u0010\bR&\u0010Ë\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÈ\u0001\u0010\u001a\u001a\u0005\bÉ\u0001\u0010\u001c\"\u0005\bÊ\u0001\u0010\bR&\u0010Ï\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u0010\u001a\u001a\u0005\bÍ\u0001\u0010\u001c\"\u0005\bÎ\u0001\u0010\bR&\u0010Ó\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010\u001a\u001a\u0005\bÑ\u0001\u0010\u001c\"\u0005\bÒ\u0001\u0010\bR&\u0010×\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÔ\u0001\u0010\u001a\u001a\u0005\bÕ\u0001\u0010\u001c\"\u0005\bÖ\u0001\u0010\bR&\u0010Û\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010\u001a\u001a\u0005\bÙ\u0001\u0010\u001c\"\u0005\bÚ\u0001\u0010\bR&\u0010ß\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÜ\u0001\u0010\u001a\u001a\u0005\bÝ\u0001\u0010\u001c\"\u0005\bÞ\u0001\u0010\bR&\u0010ã\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bà\u0001\u0010\u001a\u001a\u0005\bá\u0001\u0010\u001c\"\u0005\bâ\u0001\u0010\bR%\u0010æ\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b(\u0010\u001a\u001a\u0005\bä\u0001\u0010\u001c\"\u0005\bå\u0001\u0010\bR&\u0010ê\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bç\u0001\u0010\u001a\u001a\u0005\bè\u0001\u0010\u001c\"\u0005\bé\u0001\u0010\bR&\u0010î\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bë\u0001\u0010\u001a\u001a\u0005\bì\u0001\u0010\u001c\"\u0005\bí\u0001\u0010\bR&\u0010ñ\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010\u001a\u001a\u0005\bï\u0001\u0010\u001c\"\u0005\bð\u0001\u0010\bR&\u0010ô\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010\u001a\u001a\u0005\bò\u0001\u0010\u001c\"\u0005\bó\u0001\u0010\bR&\u0010÷\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010\u001a\u001a\u0005\bõ\u0001\u0010\u001c\"\u0005\bö\u0001\u0010\bR&\u0010ù\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bµ\u0001\u0010\u001a\u001a\u0005\b\u0092\u0001\u0010\u001c\"\u0005\bø\u0001\u0010\bR&\u0010û\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b½\u0001\u0010\u001a\u001a\u0005\b\u009e\u0001\u0010\u001c\"\u0005\bú\u0001\u0010\bR&\u0010ý\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¹\u0001\u0010\u001a\u001a\u0005\b\u009a\u0001\u0010\u001c\"\u0005\bü\u0001\u0010\bR%\u0010ÿ\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0097\u0001\u0010\u001a\u001a\u0004\b\u001a\u0010\u001c\"\u0005\bþ\u0001\u0010\bR&\u0010\u0081\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010\u001a\u001a\u0005\b\u0096\u0001\u0010\u001c\"\u0005\b\u0080\u0002\u0010\bR%\u0010\u0083\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\"\u0010\u001a\u001a\u0005\b¸\u0001\u0010\u001c\"\u0005\b\u0082\u0002\u0010\bR&\u0010\u0086\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0002\u0010\u001a\u001a\u0005\bÜ\u0001\u0010\u001c\"\u0005\b\u0085\u0002\u0010\bR&\u0010\u0088\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010\u001a\u001a\u0005\bÐ\u0001\u0010\u001c\"\u0005\b\u0087\u0002\u0010\bR&\u0010\u008a\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010\u001a\u001a\u0005\bÔ\u0001\u0010\u001c\"\u0005\b\u0089\u0002\u0010\bR&\u0010\u008c\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010\u001a\u001a\u0005\bØ\u0001\u0010\u001c\"\u0005\b\u008b\u0002\u0010\bR&\u0010\u008e\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010\u001a\u001a\u0005\bÌ\u0001\u0010\u001c\"\u0005\b\u008d\u0002\u0010\bR&\u0010\u0090\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010\u001a\u001a\u0005\b°\u0001\u0010\u001c\"\u0005\b\u008f\u0002\u0010\bR&\u0010\u0092\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010\u001a\u001a\u0005\b¬\u0001\u0010\u001c\"\u0005\b\u0091\u0002\u0010\bR&\u0010\u0094\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010\u001a\u001a\u0005\bÀ\u0001\u0010\u001c\"\u0005\b\u0093\u0002\u0010\bR&\u0010\u0096\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010\u001a\u001a\u0005\bà\u0001\u0010\u001c\"\u0005\b\u0095\u0002\u0010\bR&\u0010\u0098\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010\u001a\u001a\u0005\b´\u0001\u0010\u001c\"\u0005\b\u0097\u0002\u0010\bR&\u0010\u009a\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bõ\u0001\u0010\u001a\u001a\u0005\b¼\u0001\u0010\u001c\"\u0005\b\u0099\u0002\u0010\bR&\u0010\u009c\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bï\u0001\u0010\u001a\u001a\u0005\bÄ\u0001\u0010\u001c\"\u0005\b\u009b\u0002\u0010\bR&\u0010\u009e\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÙ\u0001\u0010\u001a\u001a\u0005\bÈ\u0001\u0010\u001c\"\u0005\b\u009d\u0002\u0010\bR%\u0010 \u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÅ\u0001\u0010\u001a\u001a\u0004\bp\u0010\u001c\"\u0005\b\u009f\u0002\u0010\bR%\u0010¢\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b+\u0010\u001a\u001a\u0005\b\u0087\u0001\u0010\u001c\"\u0005\b¡\u0002\u0010\bR&\u0010¥\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0002\u0010\u001a\u001a\u0005\b\u0083\u0001\u0010\u001c\"\u0005\b¤\u0002\u0010\bR%\u0010§\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÝ\u0001\u0010\u001a\u001a\u0004\b|\u0010\u001c\"\u0005\b¦\u0002\u0010\bR%\u0010©\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bò\u0001\u0010\u001a\u001a\u0004\bl\u0010\u001c\"\u0005\b¨\u0002\u0010\bR&\u0010«\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bè\u0001\u0010\u001a\u001a\u0005\b\u008b\u0001\u0010\u001c\"\u0005\bª\u0002\u0010\bR%\u0010\u00ad\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bì\u0001\u0010\u001a\u001a\u0004\bw\u0010\u001c\"\u0005\b¬\u0002\u0010\bR\u001d\u0010±\u0002\u001a\u00030®\u00028\u0006¢\u0006\u0010\n\u0006\bá\u0001\u0010¯\u0002\u001a\u0006\bë\u0001\u0010°\u0002R+\u0010·\u0002\u001a\u0005\u0018\u00010²\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bä\u0001\u0010³\u0002\u001a\u0005\bL\u0010´\u0002\"\u0006\bµ\u0002\u0010¶\u0002R+\u0010¹\u0002\u001a\u0005\u0018\u00010²\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÍ\u0001\u0010³\u0002\u001a\u0005\bB\u0010´\u0002\"\u0006\b¸\u0002\u0010¶\u0002R,\u0010»\u0002\u001a\u0005\u0018\u00010²\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010³\u0002\u001a\u0006\b\u0084\u0002\u0010´\u0002\"\u0006\bº\u0002\u0010¶\u0002R,\u0010Á\u0002\u001a\u0005\u0018\u00010¼\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010½\u0002\u001a\u0006\bç\u0001\u0010¾\u0002\"\u0006\b¿\u0002\u0010À\u0002R,\u0010Ã\u0002\u001a\u0005\u0018\u00010¼\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010½\u0002\u001a\u0006\b£\u0002\u0010¾\u0002\"\u0006\bÂ\u0002\u0010À\u0002R,\u0010Æ\u0002\u001a\u0005\u0018\u00010²\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÄ\u0002\u0010³\u0002\u001a\u0006\b¥\u0001\u0010´\u0002\"\u0006\bÅ\u0002\u0010¶\u0002R\u001c\u0010Ê\u0002\u001a\u00020\u000f8\u0006¢\u0006\u0010\n\u0006\bÇ\u0002\u0010È\u0002\u001a\u0006\bÇ\u0002\u0010É\u0002R\u001b\u0010Ë\u0002\u001a\u00020\u000f8\u0006¢\u0006\u000f\n\u0005\b\t\u0010È\u0002\u001a\u0006\bÄ\u0002\u0010É\u0002¨\u0006Ì\u0002"}, d2 = {"Lcom/heytap/health/video/depth/gl/a;", "", "<init>", "()V", "", "program", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "S0", "T0", "positionHandle", "uvHandle", "b", "(II)V", "Ljava/nio/FloatBuffer;", "quad", "d", "(IILjava/nio/FloatBuffer;)V", "U0", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "viewWidthPx", "viewHeightPx", "c", "(Lcom/oplus/aiunit/vision/dxd;II)V", "I", "f", "()I", "setBackgroundProgram", "backgroundProgram", "e", "setBackgroundOutlineThenSlotProgram", "backgroundOutlineThenSlotProgram", "p0", "setStaticBgProgram", "staticBgProgram", "N", "setMiddleProgram", "middleProgram", "e0", "setPortraitProgram", "portraitProgram", "E0", "setStaticFgProgram", "staticFgProgram", "g", "C", "setBlitProgram", "blitProgram", CmcdData.STREAMING_FORMAT_HLS, "n", "setBgPosHandle", "bgPosHandle", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "y", "setBgUvHandle", "bgUvHandle", "j", "w", "setBgTexHandle", "bgTexHandle", "k", "x", "setBgTexMatrixHandle", "bgTexMatrixHandle", CmcdData.STREAM_TYPE_LIVE, "z", "setBgVisibleHandle", "bgVisibleHandle", CmcdData.OBJECT_TYPE_MANIFEST, "setBgPanHandle", "bgPanHandle", TtmlNode.TAG_P, "setBgRotationHandle", "bgRotationHandle", "o", "setBgGreenCutoutHandle", "bgGreenCutoutHandle", "setBgCutoutColorHandle", "bgCutoutColorHandle", "q", "t", "setBgSlotMaskHandle", "bgSlotMaskHandle", "r", "setBgSlotFgMaskHandle", "bgSlotFgMaskHandle", CmcdData.STREAMING_FORMAT_SS, "u", "setBgSlotMaskModeHandle", "bgSlotMaskModeHandle", "setBgSlotFgMaskModeHandle", "bgSlotFgMaskModeHandle", "v", "setBgSplitHalfModeHandle", "bgSplitHalfModeHandle", "setBgMaskOutsideColorHandle", "bgMaskOutsideColorHandle", "setBgOpaqueMaskOutsideHandle", "bgOpaqueMaskOutsideHandle", "setBgMaskOutsideVideoAlphaHandle", "bgMaskOutsideVideoAlphaHandle", "setBgSkipSlotOutsidePreviewHandle", "bgSkipSlotOutsidePreviewHandle", "getBgOutlineThresholdHandle", "setBgOutlineThresholdHandle", "bgOutlineThresholdHandle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getBgOutlineSoftnessHandle", "setBgOutlineSoftnessHandle", "bgOutlineSoftnessHandle", "B", "getBgOutlineMorphRadiusHandle", "setBgOutlineMorphRadiusHandle", "bgOutlineMorphRadiusHandle", "getBgOutlineMorphSignHandle", "setBgOutlineMorphSignHandle", "bgOutlineMorphSignHandle", "D", "getBgOutlineColorHandle", "setBgOutlineColorHandle", "bgOutlineColorHandle", "Lcom/oplus/aiunit/vision/xl6$a;", ExifInterface.LONGITUDE_EAST, "Lcom/oplus/aiunit/vision/xl6$a;", "P", "()Lcom/oplus/aiunit/vision/xl6$a;", "setOutlineHandles", "(Lcom/oplus/aiunit/vision/xl6$a;)V", "outlineHandles", UserInfo.SEX_FEMALE, "o0", "setStaticBgPosHandle", "staticBgPosHandle", "G", "y0", "setStaticBgUvHandle", "staticBgUvHandle", "H", "w0", "setStaticBgTexHandle", "staticBgTexHandle", "x0", "setStaticBgTexMatrixHandle", "staticBgTexMatrixHandle", "J", "z0", "setStaticBgVisibleHandle", "staticBgVisibleHandle", "K", "n0", "setStaticBgPanHandle", "staticBgPanHandle", "L", "r0", "setStaticBgRotationHandle", "staticBgRotationHandle", "M", "j0", "setStaticBgGreenCutoutHandle", "staticBgGreenCutoutHandle", "i0", "setStaticBgCutoutColorHandle", "staticBgCutoutColorHandle", UserInfo.SEX_OTHER, "u0", "setStaticBgSlotMaskHandle", "staticBgSlotMaskHandle", "s0", "setStaticBgSlotFgMaskHandle", "staticBgSlotFgMaskHandle", "Q", "v0", "setStaticBgSlotMaskModeHandle", "staticBgSlotMaskModeHandle", "R", "t0", "setStaticBgSlotFgMaskModeHandle", "staticBgSlotFgMaskModeHandle", "S", "k0", "setStaticBgMaskOutsideColorHandle", "staticBgMaskOutsideColorHandle", ExifInterface.GPS_DIRECTION_TRUE, "m0", "setStaticBgOpaqueMaskOutsideHandle", "staticBgOpaqueMaskOutsideHandle", "U", "l0", "setStaticBgMaskOutsideVideoAlphaHandle", "staticBgMaskOutsideVideoAlphaHandle", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "h0", "setStaticBgAlphaHandle", "staticBgAlphaHandle", ExifInterface.LONGITUDE_WEST, "D0", "setStaticFgPosHandle", "staticFgPosHandle", "X", "O0", "setStaticFgUvHandle", "staticFgUvHandle", "Y", "M0", "setStaticFgTexHandle", "staticFgTexHandle", "Z", "N0", "setStaticFgTexMatrixHandle", "staticFgTexMatrixHandle", "a0", "P0", "setStaticFgVisibleHandle", "staticFgVisibleHandle", "b0", "C0", "setStaticFgPanHandle", "staticFgPanHandle", "c0", "G0", "setStaticFgRotationHandle", "staticFgRotationHandle", "d0", "K0", "setStaticFgSlotMaskHandle", "staticFgSlotMaskHandle", "L0", "setStaticFgSlotMaskModeHandle", "staticFgSlotMaskModeHandle", "f0", "I0", "setStaticFgSlotBgMaskHandle", "staticFgSlotBgMaskHandle", "g0", "J0", "setStaticFgSlotBgMaskModeHandle", "staticFgSlotBgMaskModeHandle", "B0", "setStaticFgCenterHandle", "staticFgCenterHandle", "H0", "setStaticFgScaleHandle", "staticFgScaleHandle", "A0", "setStaticFgAlphaHandle", "staticFgAlphaHandle", "setMPosHandle", "mPosHandle", "setMUvHandle", "mUvHandle", "setMTexHandle", "mTexHandle", "setMAlphaHandle", "mAlphaHandle", "setMStraightHandle", "mStraightHandle", "setPPosHandle", "pPosHandle", "q0", "setPUvHandle", "pUvHandle", "setPTexHandle", "pTexHandle", "setPTexMatrixHandle", "pTexMatrixHandle", "setPThresholdHandle", "pThresholdHandle", "setPSoftnessHandle", "pSoftnessHandle", "setPContentTexelHandle", "pContentTexelHandle", "setPCenterHandle", "pCenterHandle", "setPScaleHandle", "pScaleHandle", "setPVisibleHandle", "pVisibleHandle", "setPPanHandle", "pPanHandle", "setPRotationHandle", "pRotationHandle", "setPSlotMaskHandle", "pSlotMaskHandle", "setPSlotMaskModeHandle", "pSlotMaskModeHandle", "setBlitPosHandle", "blitPosHandle", "setBlitUvHandle", "blitUvHandle", "F0", "setBlitTexHandle", "blitTexHandle", "setBlitShapeModeHandle", "blitShapeModeHandle", "setBlitCornerRadiusHandle", "blitCornerRadiusHandle", "setBlitViewSizeHandle", "blitViewSizeHandle", "setBlitShapeMaskHandle", "blitShapeMaskHandle", "Lcom/oplus/aiunit/vision/dwe;", "Lcom/oplus/aiunit/vision/dwe;", "()Lcom/oplus/aiunit/vision/dwe;", "shapeMaskGpu", "Lcom/heytap/health/video/depth/gl/a$c;", "Lcom/heytap/health/video/depth/gl/a$c;", "()Lcom/heytap/health/video/depth/gl/a$c;", "setBgRingHandles", "(Lcom/heytap/health/video/depth/gl/a$c;)V", "bgRingHandles", "setBgOutlineThenSlotRingHandles", "bgOutlineThenSlotRingHandles", "setStaticBgRingHandles", "staticBgRingHandles", "Lcom/heytap/health/video/depth/gl/a$b;", "Lcom/heytap/health/video/depth/gl/a$b;", "()Lcom/heytap/health/video/depth/gl/a$b;", "setPortraitRingRemapHandles", "(Lcom/heytap/health/video/depth/gl/a$b;)V", "portraitRingRemapHandles", "setStaticFgRingRemapHandles", "staticFgRingRemapHandles", "Q0", "setMiddleRingHandles", "middleRingHandles", "R0", "Ljava/nio/FloatBuffer;", "()Ljava/nio/FloatBuffer;", "vertexBuffer", "uvBuffer", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: A, reason: from kotlin metadata */
    public int bgOutlineSoftnessHandle;

    /* renamed from: A0, reason: from kotlin metadata */
    public int pRotationHandle;

    /* renamed from: B, reason: from kotlin metadata */
    public int bgOutlineMorphRadiusHandle;

    /* renamed from: B0, reason: from kotlin metadata */
    public int pSlotMaskHandle;

    /* renamed from: C, reason: from kotlin metadata */
    public int bgOutlineMorphSignHandle;

    /* renamed from: C0, reason: from kotlin metadata */
    public int pSlotMaskModeHandle;

    /* renamed from: D, reason: from kotlin metadata */
    public int bgOutlineColorHandle;

    /* renamed from: D0, reason: from kotlin metadata */
    public int blitPosHandle;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public xl6.Handles outlineHandles;

    /* renamed from: E0, reason: from kotlin metadata */
    public int blitUvHandle;

    /* renamed from: F, reason: from kotlin metadata */
    public int staticBgPosHandle;

    /* renamed from: F0, reason: from kotlin metadata */
    public int blitTexHandle;

    /* renamed from: G, reason: from kotlin metadata */
    public int staticBgUvHandle;

    /* renamed from: G0, reason: from kotlin metadata */
    public int blitShapeModeHandle;

    /* renamed from: H, reason: from kotlin metadata */
    public int staticBgTexHandle;

    /* renamed from: H0, reason: from kotlin metadata */
    public int blitCornerRadiusHandle;

    /* renamed from: I, reason: from kotlin metadata */
    public int staticBgTexMatrixHandle;

    /* renamed from: I0, reason: from kotlin metadata */
    public int blitViewSizeHandle;

    /* renamed from: J, reason: from kotlin metadata */
    public int staticBgVisibleHandle;

    /* renamed from: J0, reason: from kotlin metadata */
    public int blitShapeMaskHandle;

    /* renamed from: K, reason: from kotlin metadata */
    public int staticBgPanHandle;

    /* renamed from: K0, reason: from kotlin metadata */
    @NotNull
    public final dwe shapeMaskGpu = new dwe();

    /* renamed from: L, reason: from kotlin metadata */
    public int staticBgRotationHandle;

    /* renamed from: L0, reason: from kotlin metadata */
    @Nullable
    public c bgRingHandles;

    /* renamed from: M, reason: from kotlin metadata */
    public int staticBgGreenCutoutHandle;

    /* renamed from: M0, reason: from kotlin metadata */
    @Nullable
    public c bgOutlineThenSlotRingHandles;

    /* renamed from: N, reason: from kotlin metadata */
    public int staticBgCutoutColorHandle;

    /* renamed from: N0, reason: from kotlin metadata */
    @Nullable
    public c staticBgRingHandles;

    /* renamed from: O, reason: from kotlin metadata */
    public int staticBgSlotMaskHandle;

    /* renamed from: O0, reason: from kotlin metadata */
    @Nullable
    public b portraitRingRemapHandles;

    /* renamed from: P, reason: from kotlin metadata */
    public int staticBgSlotFgMaskHandle;

    /* renamed from: P0, reason: from kotlin metadata */
    @Nullable
    public b staticFgRingRemapHandles;

    /* renamed from: Q, reason: from kotlin metadata */
    public int staticBgSlotMaskModeHandle;

    /* renamed from: Q0, reason: from kotlin metadata */
    @Nullable
    public c middleRingHandles;

    /* renamed from: R, reason: from kotlin metadata */
    public int staticBgSlotFgMaskModeHandle;

    /* renamed from: R0, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: S, reason: from kotlin metadata */
    public int staticBgMaskOutsideColorHandle;

    /* renamed from: S0, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    /* renamed from: T, reason: from kotlin metadata */
    public int staticBgOpaqueMaskOutsideHandle;

    /* renamed from: U, reason: from kotlin metadata */
    public int staticBgMaskOutsideVideoAlphaHandle;

    /* renamed from: V, reason: from kotlin metadata */
    public int staticBgAlphaHandle;

    /* renamed from: W, reason: from kotlin metadata */
    public int staticFgPosHandle;

    /* renamed from: X, reason: from kotlin metadata */
    public int staticFgUvHandle;

    /* renamed from: Y, reason: from kotlin metadata */
    public int staticFgTexHandle;

    /* renamed from: Z, reason: from kotlin metadata */
    public int staticFgTexMatrixHandle;

    /* renamed from: a, reason: from kotlin metadata */
    public int backgroundProgram;

    /* renamed from: a0, reason: from kotlin metadata */
    public int staticFgVisibleHandle;

    /* renamed from: b, reason: from kotlin metadata */
    public int backgroundOutlineThenSlotProgram;

    /* renamed from: b0, reason: from kotlin metadata */
    public int staticFgPanHandle;

    /* renamed from: c, reason: from kotlin metadata */
    public int staticBgProgram;

    /* renamed from: c0, reason: from kotlin metadata */
    public int staticFgRotationHandle;

    /* renamed from: d, reason: from kotlin metadata */
    public int middleProgram;

    /* renamed from: d0, reason: from kotlin metadata */
    public int staticFgSlotMaskHandle;

    /* renamed from: e, reason: from kotlin metadata */
    public int portraitProgram;

    /* renamed from: e0, reason: from kotlin metadata */
    public int staticFgSlotMaskModeHandle;

    /* renamed from: f, reason: from kotlin metadata */
    public int staticFgProgram;

    /* renamed from: f0, reason: from kotlin metadata */
    public int staticFgSlotBgMaskHandle;

    /* renamed from: g, reason: from kotlin metadata */
    public int blitProgram;

    /* renamed from: g0, reason: from kotlin metadata */
    public int staticFgSlotBgMaskModeHandle;

    /* renamed from: h, reason: from kotlin metadata */
    public int bgPosHandle;

    /* renamed from: h0, reason: from kotlin metadata */
    public int staticFgCenterHandle;

    /* renamed from: i, reason: from kotlin metadata */
    public int bgUvHandle;

    /* renamed from: i0, reason: from kotlin metadata */
    public int staticFgScaleHandle;

    /* renamed from: j, reason: from kotlin metadata */
    public int bgTexHandle;

    /* renamed from: j0, reason: from kotlin metadata */
    public int staticFgAlphaHandle;

    /* renamed from: k, reason: from kotlin metadata */
    public int bgTexMatrixHandle;

    /* renamed from: k0, reason: from kotlin metadata */
    public int mPosHandle;

    /* renamed from: l, reason: from kotlin metadata */
    public int bgVisibleHandle;

    /* renamed from: l0, reason: from kotlin metadata */
    public int mUvHandle;

    /* renamed from: m, reason: from kotlin metadata */
    public int bgPanHandle;

    /* renamed from: m0, reason: from kotlin metadata */
    public int mTexHandle;

    /* renamed from: n, reason: from kotlin metadata */
    public int bgRotationHandle;

    /* renamed from: n0, reason: from kotlin metadata */
    public int mAlphaHandle;

    /* renamed from: o, reason: from kotlin metadata */
    public int bgGreenCutoutHandle;

    /* renamed from: o0, reason: from kotlin metadata */
    public int mStraightHandle;

    /* renamed from: p, reason: from kotlin metadata */
    public int bgCutoutColorHandle;

    /* renamed from: p0, reason: from kotlin metadata */
    public int pPosHandle;

    /* renamed from: q, reason: from kotlin metadata */
    public int bgSlotMaskHandle;

    /* renamed from: q0, reason: from kotlin metadata */
    public int pUvHandle;

    /* renamed from: r, reason: from kotlin metadata */
    public int bgSlotFgMaskHandle;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public int pTexHandle;

    /* renamed from: s, reason: from kotlin metadata */
    public int bgSlotMaskModeHandle;

    /* renamed from: s0, reason: from kotlin metadata */
    public int pTexMatrixHandle;

    /* renamed from: t, reason: from kotlin metadata */
    public int bgSlotFgMaskModeHandle;

    /* renamed from: t0, reason: from kotlin metadata */
    public int pThresholdHandle;

    /* renamed from: u, reason: from kotlin metadata */
    public int bgSplitHalfModeHandle;

    /* renamed from: u0, reason: from kotlin metadata */
    public int pSoftnessHandle;

    /* renamed from: v, reason: from kotlin metadata */
    public int bgMaskOutsideColorHandle;

    /* renamed from: v0, reason: from kotlin metadata */
    public int pContentTexelHandle;

    /* renamed from: w, reason: from kotlin metadata */
    public int bgOpaqueMaskOutsideHandle;

    /* renamed from: w0, reason: from kotlin metadata */
    public int pCenterHandle;

    /* renamed from: x, reason: from kotlin metadata */
    public int bgMaskOutsideVideoAlphaHandle;

    /* renamed from: x0, reason: from kotlin metadata */
    public int pScaleHandle;

    /* renamed from: y, reason: from kotlin metadata */
    public int bgSkipSlotOutsidePreviewHandle;

    /* renamed from: y0, reason: from kotlin metadata */
    public int pVisibleHandle;

    /* renamed from: z, reason: from kotlin metadata */
    public int bgOutlineThresholdHandle;

    /* renamed from: z0, reason: from kotlin metadata */
    public int pPanHandle;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\b\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/video/depth/gl/a$b;", "", "", "active", "bBounds", "<init>", "(II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "setActive", "(I)V", "b", "setBBounds", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        public int active;

        /* renamed from: b, reason: from kotlin metadata */
        public int bBounds;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/video/depth/gl/a$b$a;", "", "<init>", "()V", "", "program", "Lcom/heytap/health/video/depth/gl/a$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/health/video/depth/gl/a$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.video.depth.gl.a$b$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final b a(int program) {
                return new b(GLES20.glGetUniformLocation(program, "uRingActive"), GLES20.glGetUniformLocation(program, "uRingBBounds"));
            }

            public Companion() {
            }
        }

        public b(int i, int i2) {
            this.active = i;
            this.bBounds = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getActive() {
            return this.active;
        }

        /* renamed from: b, reason: from getter */
        public final int getBBounds() {
            return this.bBounds;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u001f\u0018\u0000  2\u00020\u0001:\u0001\rBW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001f\u0010\u0011¨\u0006!"}, d2 = {"Lcom/heytap/health/video/depth/gl/a$c;", "", "", "active", "bBounds", "alpha", "contentCenterPx", "contentSizePx", "shapeMode", "cornerRadius", "shapeMask", "<init>", "(IIIIIIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "setActive", "(I)V", "b", "c", "setBBounds", "setAlpha", "d", "setContentCenterPx", "e", "setContentSizePx", "f", CmcdData.STREAMING_FORMAT_HLS, "setShapeMode", "g", "setCornerRadius", "setShapeMask", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        public int active;

        /* renamed from: b, reason: from kotlin metadata */
        public int bBounds;

        /* renamed from: c, reason: from kotlin metadata */
        public int alpha;

        /* renamed from: d, reason: from kotlin metadata */
        public int contentCenterPx;

        /* renamed from: e, reason: from kotlin metadata */
        public int contentSizePx;

        /* renamed from: f, reason: from kotlin metadata */
        public int shapeMode;

        /* renamed from: g, reason: from kotlin metadata */
        public int cornerRadius;

        /* renamed from: h, reason: from kotlin metadata */
        public int shapeMask;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/video/depth/gl/a$c$a;", "", "<init>", "()V", "", "program", "Lcom/heytap/health/video/depth/gl/a$c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/health/video/depth/gl/a$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.video.depth.gl.a$c$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final c a(int program) {
                return new c(GLES20.glGetUniformLocation(program, "uRingActive"), GLES20.glGetUniformLocation(program, "uRingBBounds"), GLES20.glGetUniformLocation(program, "uRingAlpha"), GLES20.glGetUniformLocation(program, "uRingContentCenterPx"), GLES20.glGetUniformLocation(program, "uRingContentSizePx"), GLES20.glGetUniformLocation(program, "uShapeMode"), GLES20.glGetUniformLocation(program, "uCornerRadiusPx"), GLES20.glGetUniformLocation(program, "uShapeMask"));
            }

            public Companion() {
            }
        }

        public c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.active = i;
            this.bBounds = i2;
            this.alpha = i3;
            this.contentCenterPx = i4;
            this.contentSizePx = i5;
            this.shapeMode = i6;
            this.cornerRadius = i7;
            this.shapeMask = i8;
        }

        /* renamed from: a, reason: from getter */
        public final int getActive() {
            return this.active;
        }

        /* renamed from: b, reason: from getter */
        public final int getAlpha() {
            return this.alpha;
        }

        /* renamed from: c, reason: from getter */
        public final int getBBounds() {
            return this.bBounds;
        }

        /* renamed from: d, reason: from getter */
        public final int getContentCenterPx() {
            return this.contentCenterPx;
        }

        /* renamed from: e, reason: from getter */
        public final int getContentSizePx() {
            return this.contentSizePx;
        }

        /* renamed from: f, reason: from getter */
        public final int getCornerRadius() {
            return this.cornerRadius;
        }

        /* renamed from: g, reason: from getter */
        public final int getShapeMask() {
            return this.shapeMask;
        }

        /* renamed from: h, reason: from getter */
        public final int getShapeMode() {
            return this.shapeMode;
        }
    }

    public a() {
        wm5 wm5Var = wm5.a;
        this.vertexBuffer = wm5Var.c(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.uvBuffer = wm5Var.c(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    /* renamed from: A, reason: from getter */
    public final int getBlitCornerRadiusHandle() {
        return this.blitCornerRadiusHandle;
    }

    /* renamed from: A0, reason: from getter */
    public final int getStaticFgAlphaHandle() {
        return this.staticFgAlphaHandle;
    }

    /* renamed from: B, reason: from getter */
    public final int getBlitPosHandle() {
        return this.blitPosHandle;
    }

    /* renamed from: B0, reason: from getter */
    public final int getStaticFgCenterHandle() {
        return this.staticFgCenterHandle;
    }

    /* renamed from: C, reason: from getter */
    public final int getBlitProgram() {
        return this.blitProgram;
    }

    /* renamed from: C0, reason: from getter */
    public final int getStaticFgPanHandle() {
        return this.staticFgPanHandle;
    }

    /* renamed from: D, reason: from getter */
    public final int getBlitShapeMaskHandle() {
        return this.blitShapeMaskHandle;
    }

    /* renamed from: D0, reason: from getter */
    public final int getStaticFgPosHandle() {
        return this.staticFgPosHandle;
    }

    /* renamed from: E, reason: from getter */
    public final int getBlitShapeModeHandle() {
        return this.blitShapeModeHandle;
    }

    /* renamed from: E0, reason: from getter */
    public final int getStaticFgProgram() {
        return this.staticFgProgram;
    }

    /* renamed from: F, reason: from getter */
    public final int getBlitTexHandle() {
        return this.blitTexHandle;
    }

    @Nullable
    /* renamed from: F0, reason: from getter */
    public final b getStaticFgRingRemapHandles() {
        return this.staticFgRingRemapHandles;
    }

    /* renamed from: G, reason: from getter */
    public final int getBlitUvHandle() {
        return this.blitUvHandle;
    }

    /* renamed from: G0, reason: from getter */
    public final int getStaticFgRotationHandle() {
        return this.staticFgRotationHandle;
    }

    /* renamed from: H, reason: from getter */
    public final int getBlitViewSizeHandle() {
        return this.blitViewSizeHandle;
    }

    /* renamed from: H0, reason: from getter */
    public final int getStaticFgScaleHandle() {
        return this.staticFgScaleHandle;
    }

    /* renamed from: I, reason: from getter */
    public final int getMAlphaHandle() {
        return this.mAlphaHandle;
    }

    /* renamed from: I0, reason: from getter */
    public final int getStaticFgSlotBgMaskHandle() {
        return this.staticFgSlotBgMaskHandle;
    }

    /* renamed from: J, reason: from getter */
    public final int getMPosHandle() {
        return this.mPosHandle;
    }

    /* renamed from: J0, reason: from getter */
    public final int getStaticFgSlotBgMaskModeHandle() {
        return this.staticFgSlotBgMaskModeHandle;
    }

    /* renamed from: K, reason: from getter */
    public final int getMStraightHandle() {
        return this.mStraightHandle;
    }

    /* renamed from: K0, reason: from getter */
    public final int getStaticFgSlotMaskHandle() {
        return this.staticFgSlotMaskHandle;
    }

    /* renamed from: L, reason: from getter */
    public final int getMTexHandle() {
        return this.mTexHandle;
    }

    /* renamed from: L0, reason: from getter */
    public final int getStaticFgSlotMaskModeHandle() {
        return this.staticFgSlotMaskModeHandle;
    }

    /* renamed from: M, reason: from getter */
    public final int getMUvHandle() {
        return this.mUvHandle;
    }

    /* renamed from: M0, reason: from getter */
    public final int getStaticFgTexHandle() {
        return this.staticFgTexHandle;
    }

    /* renamed from: N, reason: from getter */
    public final int getMiddleProgram() {
        return this.middleProgram;
    }

    /* renamed from: N0, reason: from getter */
    public final int getStaticFgTexMatrixHandle() {
        return this.staticFgTexMatrixHandle;
    }

    @Nullable
    /* renamed from: O, reason: from getter */
    public final c getMiddleRingHandles() {
        return this.middleRingHandles;
    }

    /* renamed from: O0, reason: from getter */
    public final int getStaticFgUvHandle() {
        return this.staticFgUvHandle;
    }

    @Nullable
    /* renamed from: P, reason: from getter */
    public final xl6.Handles getOutlineHandles() {
        return this.outlineHandles;
    }

    /* renamed from: P0, reason: from getter */
    public final int getStaticFgVisibleHandle() {
        return this.staticFgVisibleHandle;
    }

    /* renamed from: Q, reason: from getter */
    public final int getPCenterHandle() {
        return this.pCenterHandle;
    }

    @NotNull
    /* renamed from: Q0, reason: from getter */
    public final FloatBuffer getUvBuffer() {
        return this.uvBuffer;
    }

    /* renamed from: R, reason: from getter */
    public final int getPContentTexelHandle() {
        return this.pContentTexelHandle;
    }

    @NotNull
    /* renamed from: R0, reason: from getter */
    public final FloatBuffer getVertexBuffer() {
        return this.vertexBuffer;
    }

    /* renamed from: S, reason: from getter */
    public final int getPPanHandle() {
        return this.pPanHandle;
    }

    public final void S0() {
        wm5 wm5Var = wm5.a;
        rl5 rl5Var = rl5.a;
        int iF = wm5Var.f("\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ", rl5Var.a(), "BG");
        this.backgroundProgram = iF;
        this.bgPosHandle = GLES20.glGetAttribLocation(iF, "aPosition");
        this.bgUvHandle = GLES20.glGetAttribLocation(this.backgroundProgram, "aTexCoord");
        this.bgTexHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uTexture");
        this.bgTexMatrixHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uTexMatrix");
        this.bgVisibleHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uVisible");
        this.bgPanHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uPan");
        this.bgRotationHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uRotation");
        this.bgGreenCutoutHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uGreenCutout");
        this.bgCutoutColorHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uCutoutColor");
        this.bgSlotMaskHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uSlotMask");
        this.bgSlotFgMaskHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uSlotFgMask");
        this.bgSlotMaskModeHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uSlotMaskMode");
        this.bgSlotFgMaskModeHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uSlotFgMaskMode");
        this.bgSplitHalfModeHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uSplitHalfMode");
        this.bgMaskOutsideColorHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uMaskOutsideColor");
        this.bgOpaqueMaskOutsideHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uOpaqueMaskOutside");
        this.bgMaskOutsideVideoAlphaHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uMaskOutsideVideoAlpha");
        this.bgSkipSlotOutsidePreviewHandle = GLES20.glGetUniformLocation(this.backgroundProgram, "uSkipSlotOutsidePreview");
        c.Companion companion = c.INSTANCE;
        this.bgRingHandles = companion.a(this.backgroundProgram);
        int iF2 = wm5Var.f("\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ", rl5Var.b(), "BG_OUTLINE_THEN_SLOT");
        this.backgroundOutlineThenSlotProgram = iF2;
        if (iF2 != 0) {
            a(iF2);
        } else {
            tho.b("DepthPreviewGlPrograms", "BG_OUTLINE_THEN_SLOT program=0; outline-only will fallback plain BG");
        }
        xl6 xl6Var = xl6.a;
        xl6.Handles aVarB = xl6Var.b();
        this.outlineHandles = aVarB;
        if (aVarB != null && aVarB.getProgram() == 0) {
            tho.b("DepthPreviewGlPrograms", "OUTLINE program=0; depth+outline will miss outline layer");
            xl6Var.c(this.outlineHandles);
            this.outlineHandles = null;
        }
        int iF3 = wm5Var.f("\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vTexCoord = aTexCoord.xy;\n                // 全屏四边形上与纹理 UV 同值。小 quad 的 vTexCoord 是图内 UV，B 圈裁切必须用屏幕坐标。\n                vDisplayCoord = vec2(aPosition.x * 0.5 + 0.5, 0.5 - aPosition.y * 0.5);\n            }\n        ", rl5Var.d(), "MIDDLE");
        this.middleProgram = iF3;
        this.mPosHandle = GLES20.glGetAttribLocation(iF3, "aPosition");
        this.mUvHandle = GLES20.glGetAttribLocation(this.middleProgram, "aTexCoord");
        this.mTexHandle = GLES20.glGetUniformLocation(this.middleProgram, "uImage");
        this.mAlphaHandle = GLES20.glGetUniformLocation(this.middleProgram, "uAlpha");
        this.mStraightHandle = GLES20.glGetUniformLocation(this.middleProgram, "uStraightSource");
        this.middleRingHandles = companion.a(this.middleProgram);
        int iF4 = wm5Var.f("\n            attribute vec4 aPosition;\n            uniform vec2 uCenter;\n            uniform vec2 uScale;\n            varying vec2 vDisplayCoord;\n            void main() {\n                vec2 transformed = aPosition.xy * uScale + uCenter;\n                gl_Position = vec4(transformed, 0.0, 1.0);\n                // slot 蒙版与预览坑位同系，须随景深顶点变换映射到屏幕 0..1\n                vDisplayCoord = vec2(\n                    transformed.x * 0.5 + 0.5,\n                    1.0 - (transformed.y * 0.5 + 0.5)\n                );\n            }\n        ", rl5Var.e(), "PORTRAIT");
        this.portraitProgram = iF4;
        this.pPosHandle = GLES20.glGetAttribLocation(iF4, "aPosition");
        this.pUvHandle = GLES20.glGetAttribLocation(this.portraitProgram, "aTexCoord");
        this.pTexHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uTexture");
        this.pTexMatrixHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uTexMatrix");
        this.pThresholdHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uThreshold");
        this.pSoftnessHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uSoftness");
        this.pContentTexelHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uContentTexel");
        this.pCenterHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uCenter");
        this.pScaleHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uScale");
        this.pVisibleHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uVisible");
        this.pPanHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uPan");
        this.pRotationHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uRotation");
        this.pSlotMaskHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uSlotMask");
        this.pSlotMaskModeHandle = GLES20.glGetUniformLocation(this.portraitProgram, "uSlotMaskMode");
        b.Companion companion2 = b.INSTANCE;
        this.portraitRingRemapHandles = companion2.a(this.portraitProgram);
        int iF5 = wm5Var.f("\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n                gl_Position = aPosition;\n                vTexCoord = aTexCoord.xy;\n            }\n        ", rl5Var.c(), "BLIT");
        this.blitProgram = iF5;
        this.blitPosHandle = GLES20.glGetAttribLocation(iF5, "aPosition");
        this.blitUvHandle = GLES20.glGetAttribLocation(this.blitProgram, "aTexCoord");
        this.blitTexHandle = GLES20.glGetUniformLocation(this.blitProgram, "uImage");
        this.blitShapeModeHandle = GLES20.glGetUniformLocation(this.blitProgram, "uShapeMode");
        this.blitCornerRadiusHandle = GLES20.glGetUniformLocation(this.blitProgram, "uCornerRadiusPx");
        this.blitViewSizeHandle = GLES20.glGetUniformLocation(this.blitProgram, "uViewSize");
        this.blitShapeMaskHandle = GLES20.glGetUniformLocation(this.blitProgram, "uShapeMask");
        this.staticBgProgram = wm5Var.f("\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ", rl5Var.h(), "STATIC_BG");
        this.staticFgProgram = wm5Var.f("\n            attribute vec4 aPosition;\n            uniform vec2 uCenter;\n            uniform vec2 uScale;\n            varying vec2 vDisplayCoord;\n            void main() {\n                vec2 transformed = aPosition.xy * uScale + uCenter;\n                gl_Position = vec4(transformed, 0.0, 1.0);\n                // slot 蒙版与预览坑位同系，须随景深顶点变换映射到屏幕 0..1\n                vDisplayCoord = vec2(\n                    transformed.x * 0.5 + 0.5,\n                    1.0 - (transformed.y * 0.5 + 0.5)\n                );\n            }\n        ", rl5Var.i(), "STATIC_FG");
        this.staticBgPosHandle = GLES20.glGetAttribLocation(this.staticBgProgram, "aPosition");
        this.staticBgUvHandle = GLES20.glGetAttribLocation(this.staticBgProgram, "aTexCoord");
        this.staticBgTexHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uTexture");
        this.staticBgTexMatrixHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uTexMatrix");
        this.staticBgVisibleHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uVisible");
        this.staticBgPanHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uPan");
        this.staticBgRotationHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uRotation");
        this.staticBgGreenCutoutHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uGreenCutout");
        this.staticBgCutoutColorHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uCutoutColor");
        this.staticBgSlotMaskHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uSlotMask");
        this.staticBgSlotFgMaskHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uSlotFgMask");
        this.staticBgSlotMaskModeHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uSlotMaskMode");
        this.staticBgSlotFgMaskModeHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uSlotFgMaskMode");
        this.staticBgMaskOutsideColorHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uMaskOutsideColor");
        this.staticBgOpaqueMaskOutsideHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uOpaqueMaskOutside");
        this.staticBgMaskOutsideVideoAlphaHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uMaskOutsideVideoAlpha");
        this.staticBgAlphaHandle = GLES20.glGetUniformLocation(this.staticBgProgram, "uAlpha");
        this.staticBgRingHandles = companion.a(this.staticBgProgram);
        this.staticFgPosHandle = GLES20.glGetAttribLocation(this.staticFgProgram, "aPosition");
        this.staticFgUvHandle = GLES20.glGetAttribLocation(this.staticFgProgram, "aTexCoord");
        this.staticFgTexHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uTexture");
        this.staticFgTexMatrixHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uTexMatrix");
        this.staticFgVisibleHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uVisible");
        this.staticFgPanHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uPan");
        this.staticFgRotationHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uRotation");
        this.staticFgSlotMaskHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uSlotMask");
        this.staticFgSlotMaskModeHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uSlotMaskMode");
        this.staticFgSlotBgMaskHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uSlotBgMask");
        this.staticFgSlotBgMaskModeHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uSlotBgMaskMode");
        this.staticFgCenterHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uCenter");
        this.staticFgScaleHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uScale");
        this.staticFgAlphaHandle = GLES20.glGetUniformLocation(this.staticFgProgram, "uAlpha");
        this.staticFgRingRemapHandles = companion2.a(this.staticFgProgram);
    }

    /* renamed from: T, reason: from getter */
    public final int getPPosHandle() {
        return this.pPosHandle;
    }

    public final void T0() {
        this.shapeMaskGpu.d();
        xl6.a.c(this.outlineHandles);
        this.outlineHandles = null;
        int i = this.backgroundOutlineThenSlotProgram;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.backgroundOutlineThenSlotProgram = 0;
        }
        int i2 = this.backgroundProgram;
        if (i2 != 0) {
            GLES20.glDeleteProgram(i2);
            this.backgroundProgram = 0;
        }
        int i3 = this.middleProgram;
        if (i3 != 0) {
            GLES20.glDeleteProgram(i3);
            this.middleProgram = 0;
        }
        int i4 = this.portraitProgram;
        if (i4 != 0) {
            GLES20.glDeleteProgram(i4);
            this.portraitProgram = 0;
        }
        int i5 = this.staticBgProgram;
        if (i5 != 0) {
            GLES20.glDeleteProgram(i5);
            this.staticBgProgram = 0;
        }
        int i6 = this.staticFgProgram;
        if (i6 != 0) {
            GLES20.glDeleteProgram(i6);
            this.staticFgProgram = 0;
        }
        int i7 = this.blitProgram;
        if (i7 != 0) {
            GLES20.glDeleteProgram(i7);
            this.blitProgram = 0;
        }
    }

    /* renamed from: U, reason: from getter */
    public final int getPRotationHandle() {
        return this.pRotationHandle;
    }

    public final void U0(int positionHandle, int uvHandle) {
        if (positionHandle >= 0) {
            GLES20.glDisableVertexAttribArray(positionHandle);
        }
        if (uvHandle >= 0) {
            GLES20.glDisableVertexAttribArray(uvHandle);
        }
    }

    /* renamed from: V, reason: from getter */
    public final int getPScaleHandle() {
        return this.pScaleHandle;
    }

    /* renamed from: W, reason: from getter */
    public final int getPSlotMaskHandle() {
        return this.pSlotMaskHandle;
    }

    /* renamed from: X, reason: from getter */
    public final int getPSlotMaskModeHandle() {
        return this.pSlotMaskModeHandle;
    }

    /* renamed from: Y, reason: from getter */
    public final int getPSoftnessHandle() {
        return this.pSoftnessHandle;
    }

    /* renamed from: Z, reason: from getter */
    public final int getPTexHandle() {
        return this.pTexHandle;
    }

    public final void a(int program) {
        if (program == 0) {
            return;
        }
        this.bgOutlineThresholdHandle = GLES20.glGetUniformLocation(program, "uThreshold");
        this.bgOutlineSoftnessHandle = GLES20.glGetUniformLocation(program, "uSoftness");
        this.bgOutlineMorphRadiusHandle = GLES20.glGetUniformLocation(program, "uMorphRadiusDisplay");
        this.bgOutlineMorphSignHandle = GLES20.glGetUniformLocation(program, "uMorphSign");
        this.bgOutlineColorHandle = GLES20.glGetUniformLocation(program, "uOutlineColor");
        this.bgOutlineThenSlotRingHandles = c.INSTANCE.a(program);
    }

    /* renamed from: a0, reason: from getter */
    public final int getPTexMatrixHandle() {
        return this.pTexMatrixHandle;
    }

    public final void b(int positionHandle, int uvHandle) {
        if (positionHandle >= 0) {
            this.vertexBuffer.position(0);
            GLES20.glEnableVertexAttribArray(positionHandle);
            GLES20.glVertexAttribPointer(positionHandle, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
        }
        if (uvHandle >= 0) {
            this.uvBuffer.position(0);
            GLES20.glEnableVertexAttribArray(uvHandle);
            GLES20.glVertexAttribPointer(uvHandle, 2, 5126, false, 0, (Buffer) this.uvBuffer);
        }
    }

    /* renamed from: b0, reason: from getter */
    public final int getPThresholdHandle() {
        return this.pThresholdHandle;
    }

    public final void c(@NotNull OutlineMaskParams params, int viewWidthPx, int viewHeightPx) {
        Intrinsics.checkNotNullParameter(params, "params");
        GLES20.glUniform1f(this.bgOutlineThresholdHandle, params.getThreshold());
        GLES20.glUniform1f(this.bgOutlineSoftnessHandle, params.getSoftness());
        float fCoerceAtLeast = RangesKt.coerceAtLeast(viewWidthPx, 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(viewHeightPx, 1);
        float fE = params.e();
        float f = params.f();
        GLES20.glUniform2f(this.bgOutlineMorphRadiusHandle, fE / fCoerceAtLeast, fE / fCoerceAtLeast2);
        GLES20.glUniform1f(this.bgOutlineMorphSignHandle, f);
        GLES20.glUniform4f(this.bgOutlineColorHandle, ((params.getColorArgb() >>> 16) & 255) / 255.0f, ((params.getColorArgb() >>> 8) & 255) / 255.0f, (params.getColorArgb() & 255) / 255.0f, ((params.getColorArgb() >>> 24) & 255) / 255.0f);
    }

    /* renamed from: c0, reason: from getter */
    public final int getPUvHandle() {
        return this.pUvHandle;
    }

    public final void d(int positionHandle, int uvHandle, @NotNull FloatBuffer quad) {
        Intrinsics.checkNotNullParameter(quad, "quad");
        if (positionHandle >= 0) {
            quad.position(0);
            GLES20.glEnableVertexAttribArray(positionHandle);
            GLES20.glVertexAttribPointer(positionHandle, 2, 5126, false, 0, (Buffer) quad);
        }
        if (uvHandle >= 0) {
            this.uvBuffer.position(0);
            GLES20.glEnableVertexAttribArray(uvHandle);
            GLES20.glVertexAttribPointer(uvHandle, 2, 5126, false, 0, (Buffer) this.uvBuffer);
        }
    }

    /* renamed from: d0, reason: from getter */
    public final int getPVisibleHandle() {
        return this.pVisibleHandle;
    }

    /* renamed from: e, reason: from getter */
    public final int getBackgroundOutlineThenSlotProgram() {
        return this.backgroundOutlineThenSlotProgram;
    }

    /* renamed from: e0, reason: from getter */
    public final int getPortraitProgram() {
        return this.portraitProgram;
    }

    /* renamed from: f, reason: from getter */
    public final int getBackgroundProgram() {
        return this.backgroundProgram;
    }

    @Nullable
    /* renamed from: f0, reason: from getter */
    public final b getPortraitRingRemapHandles() {
        return this.portraitRingRemapHandles;
    }

    /* renamed from: g, reason: from getter */
    public final int getBgCutoutColorHandle() {
        return this.bgCutoutColorHandle;
    }

    @NotNull
    /* renamed from: g0, reason: from getter */
    public final dwe getShapeMaskGpu() {
        return this.shapeMaskGpu;
    }

    /* renamed from: h, reason: from getter */
    public final int getBgGreenCutoutHandle() {
        return this.bgGreenCutoutHandle;
    }

    /* renamed from: h0, reason: from getter */
    public final int getStaticBgAlphaHandle() {
        return this.staticBgAlphaHandle;
    }

    /* renamed from: i, reason: from getter */
    public final int getBgMaskOutsideColorHandle() {
        return this.bgMaskOutsideColorHandle;
    }

    /* renamed from: i0, reason: from getter */
    public final int getStaticBgCutoutColorHandle() {
        return this.staticBgCutoutColorHandle;
    }

    /* renamed from: j, reason: from getter */
    public final int getBgMaskOutsideVideoAlphaHandle() {
        return this.bgMaskOutsideVideoAlphaHandle;
    }

    /* renamed from: j0, reason: from getter */
    public final int getStaticBgGreenCutoutHandle() {
        return this.staticBgGreenCutoutHandle;
    }

    /* renamed from: k, reason: from getter */
    public final int getBgOpaqueMaskOutsideHandle() {
        return this.bgOpaqueMaskOutsideHandle;
    }

    /* renamed from: k0, reason: from getter */
    public final int getStaticBgMaskOutsideColorHandle() {
        return this.staticBgMaskOutsideColorHandle;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final c getBgOutlineThenSlotRingHandles() {
        return this.bgOutlineThenSlotRingHandles;
    }

    /* renamed from: l0, reason: from getter */
    public final int getStaticBgMaskOutsideVideoAlphaHandle() {
        return this.staticBgMaskOutsideVideoAlphaHandle;
    }

    /* renamed from: m, reason: from getter */
    public final int getBgPanHandle() {
        return this.bgPanHandle;
    }

    /* renamed from: m0, reason: from getter */
    public final int getStaticBgOpaqueMaskOutsideHandle() {
        return this.staticBgOpaqueMaskOutsideHandle;
    }

    /* renamed from: n, reason: from getter */
    public final int getBgPosHandle() {
        return this.bgPosHandle;
    }

    /* renamed from: n0, reason: from getter */
    public final int getStaticBgPanHandle() {
        return this.staticBgPanHandle;
    }

    @Nullable
    /* renamed from: o, reason: from getter */
    public final c getBgRingHandles() {
        return this.bgRingHandles;
    }

    /* renamed from: o0, reason: from getter */
    public final int getStaticBgPosHandle() {
        return this.staticBgPosHandle;
    }

    /* renamed from: p, reason: from getter */
    public final int getBgRotationHandle() {
        return this.bgRotationHandle;
    }

    /* renamed from: p0, reason: from getter */
    public final int getStaticBgProgram() {
        return this.staticBgProgram;
    }

    /* renamed from: q, reason: from getter */
    public final int getBgSkipSlotOutsidePreviewHandle() {
        return this.bgSkipSlotOutsidePreviewHandle;
    }

    @Nullable
    /* renamed from: q0, reason: from getter */
    public final c getStaticBgRingHandles() {
        return this.staticBgRingHandles;
    }

    /* renamed from: r, reason: from getter */
    public final int getBgSlotFgMaskHandle() {
        return this.bgSlotFgMaskHandle;
    }

    /* renamed from: r0, reason: from getter */
    public final int getStaticBgRotationHandle() {
        return this.staticBgRotationHandle;
    }

    /* renamed from: s, reason: from getter */
    public final int getBgSlotFgMaskModeHandle() {
        return this.bgSlotFgMaskModeHandle;
    }

    /* renamed from: s0, reason: from getter */
    public final int getStaticBgSlotFgMaskHandle() {
        return this.staticBgSlotFgMaskHandle;
    }

    /* renamed from: t, reason: from getter */
    public final int getBgSlotMaskHandle() {
        return this.bgSlotMaskHandle;
    }

    /* renamed from: t0, reason: from getter */
    public final int getStaticBgSlotFgMaskModeHandle() {
        return this.staticBgSlotFgMaskModeHandle;
    }

    /* renamed from: u, reason: from getter */
    public final int getBgSlotMaskModeHandle() {
        return this.bgSlotMaskModeHandle;
    }

    /* renamed from: u0, reason: from getter */
    public final int getStaticBgSlotMaskHandle() {
        return this.staticBgSlotMaskHandle;
    }

    /* renamed from: v, reason: from getter */
    public final int getBgSplitHalfModeHandle() {
        return this.bgSplitHalfModeHandle;
    }

    /* renamed from: v0, reason: from getter */
    public final int getStaticBgSlotMaskModeHandle() {
        return this.staticBgSlotMaskModeHandle;
    }

    /* renamed from: w, reason: from getter */
    public final int getBgTexHandle() {
        return this.bgTexHandle;
    }

    /* renamed from: w0, reason: from getter */
    public final int getStaticBgTexHandle() {
        return this.staticBgTexHandle;
    }

    /* renamed from: x, reason: from getter */
    public final int getBgTexMatrixHandle() {
        return this.bgTexMatrixHandle;
    }

    /* renamed from: x0, reason: from getter */
    public final int getStaticBgTexMatrixHandle() {
        return this.staticBgTexMatrixHandle;
    }

    /* renamed from: y, reason: from getter */
    public final int getBgUvHandle() {
        return this.bgUvHandle;
    }

    /* renamed from: y0, reason: from getter */
    public final int getStaticBgUvHandle() {
        return this.staticBgUvHandle;
    }

    /* renamed from: z, reason: from getter */
    public final int getBgVisibleHandle() {
        return this.bgVisibleHandle;
    }

    /* renamed from: z0, reason: from getter */
    public final int getStaticBgVisibleHandle() {
        return this.staticBgVisibleHandle;
    }
}
