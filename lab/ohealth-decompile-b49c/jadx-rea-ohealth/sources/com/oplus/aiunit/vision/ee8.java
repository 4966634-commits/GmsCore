package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0003\bÞ\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0012\u001e\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJM\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003R\"\u0010\u001a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001d\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010!\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u0019R\"\u0010%\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019R\"\u0010)\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0015\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010\u0019R\"\u0010-\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0015\u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010\u0019R\"\u00101\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0015\u001a\u0004\b/\u0010\u0017\"\u0004\b0\u0010\u0019R\"\u00105\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0015\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R\"\u00109\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0015\u001a\u0004\b7\u0010\u0017\"\u0004\b8\u0010\u0019R\"\u0010=\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0015\u001a\u0004\b;\u0010\u0017\"\u0004\b<\u0010\u0019R\"\u0010A\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0015\u001a\u0004\b?\u0010\u0017\"\u0004\b@\u0010\u0019R\"\u0010E\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0015\u001a\u0004\bC\u0010\u0017\"\u0004\bD\u0010\u0019R\"\u0010I\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0015\u001a\u0004\bG\u0010\u0017\"\u0004\bH\u0010\u0019R\"\u0010M\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0015\u001a\u0004\bK\u0010\u0017\"\u0004\bL\u0010\u0019R\"\u0010Q\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010\u0015\u001a\u0004\bO\u0010\u0017\"\u0004\bP\u0010\u0019R\"\u0010U\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0015\u001a\u0004\bS\u0010\u0017\"\u0004\bT\u0010\u0019R\"\u0010Y\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010\u0015\u001a\u0004\bW\u0010\u0017\"\u0004\bX\u0010\u0019R\"\u0010]\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u0015\u001a\u0004\b[\u0010\u0017\"\u0004\b\\\u0010\u0019R\"\u0010a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010\u0015\u001a\u0004\b_\u0010\u0017\"\u0004\b`\u0010\u0019R\"\u0010e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0015\u001a\u0004\bc\u0010\u0017\"\u0004\bd\u0010\u0019R\"\u0010h\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010\u0015\u001a\u0004\b\u0015\u0010\u0017\"\u0004\bg\u0010\u0019R\"\u0010l\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010\u0015\u001a\u0004\bj\u0010\u0017\"\u0004\bk\u0010\u0019R\"\u0010o\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010\u0015\u001a\u0004\bm\u0010\u0017\"\u0004\bn\u0010\u0019R\"\u0010q\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010\u0015\u001a\u0004\bb\u0010\u0017\"\u0004\bp\u0010\u0019R\"\u0010u\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010\u0015\u001a\u0004\bs\u0010\u0017\"\u0004\bt\u0010\u0019R\"\u0010y\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010\u0015\u001a\u0004\bw\u0010\u0017\"\u0004\bx\u0010\u0019R\"\u0010|\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010\u0015\u001a\u0004\bz\u0010\u0017\"\u0004\b{\u0010\u0019R\"\u0010\u007f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010\u0015\u001a\u0004\b}\u0010\u0017\"\u0004\b~\u0010\u0019R%\u0010\u0082\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b}\u0010\u0015\u001a\u0005\b\u0080\u0001\u0010\u0017\"\u0005\b\u0081\u0001\u0010\u0019R%\u0010\u0085\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bs\u0010\u0015\u001a\u0005\b\u0083\u0001\u0010\u0017\"\u0005\b\u0084\u0001\u0010\u0019R$\u0010\u0087\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bz\u0010\u0015\u001a\u0004\bi\u0010\u0017\"\u0005\b\u0086\u0001\u0010\u0019R%\u0010\u008a\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bj\u0010\u0015\u001a\u0005\b\u0088\u0001\u0010\u0017\"\u0005\b\u0089\u0001\u0010\u0019R%\u0010\u008c\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0088\u0001\u0010\u0015\u001a\u0004\bv\u0010\u0017\"\u0005\b\u008b\u0001\u0010\u0019R&\u0010\u008f\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010\u0015\u001a\u0005\b\u008d\u0001\u0010\u0017\"\u0005\b\u008e\u0001\u0010\u0019R%\u0010\u0092\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0015\u0010\u0015\u001a\u0005\b\u0090\u0001\u0010\u0017\"\u0005\b\u0091\u0001\u0010\u0019R&\u0010\u0095\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010\u0015\u001a\u0005\b\u0093\u0001\u0010\u0017\"\u0005\b\u0094\u0001\u0010\u0019R&\u0010\u0099\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010\u0015\u001a\u0005\b\u0097\u0001\u0010\u0017\"\u0005\b\u0098\u0001\u0010\u0019R&\u0010\u009d\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010\u0015\u001a\u0005\b\u009b\u0001\u0010\u0017\"\u0005\b\u009c\u0001\u0010\u0019R&\u0010¡\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010\u0015\u001a\u0005\b\u009f\u0001\u0010\u0017\"\u0005\b \u0001\u0010\u0019R&\u0010¥\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010\u0015\u001a\u0005\b£\u0001\u0010\u0017\"\u0005\b¤\u0001\u0010\u0019R&\u0010¨\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010\u0015\u001a\u0005\b\u0096\u0001\u0010\u0017\"\u0005\b§\u0001\u0010\u0019R%\u0010«\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b_\u0010\u0015\u001a\u0005\b©\u0001\u0010\u0017\"\u0005\bª\u0001\u0010\u0019R&\u0010¯\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¬\u0001\u0010\u0015\u001a\u0005\b\u00ad\u0001\u0010\u0017\"\u0005\b®\u0001\u0010\u0019R&\u0010³\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010\u0015\u001a\u0005\b±\u0001\u0010\u0017\"\u0005\b²\u0001\u0010\u0019R&\u0010·\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010\u0015\u001a\u0005\bµ\u0001\u0010\u0017\"\u0005\b¶\u0001\u0010\u0019R&\u0010»\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010\u0015\u001a\u0005\b¹\u0001\u0010\u0017\"\u0005\bº\u0001\u0010\u0019R&\u0010¿\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¼\u0001\u0010\u0015\u001a\u0005\b½\u0001\u0010\u0017\"\u0005\b¾\u0001\u0010\u0019R&\u0010Ã\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010\u0015\u001a\u0005\bÁ\u0001\u0010\u0017\"\u0005\bÂ\u0001\u0010\u0019R&\u0010Ç\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÄ\u0001\u0010\u0015\u001a\u0005\bÅ\u0001\u0010\u0017\"\u0005\bÆ\u0001\u0010\u0019R&\u0010Ë\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÈ\u0001\u0010\u0015\u001a\u0005\bÉ\u0001\u0010\u0017\"\u0005\bÊ\u0001\u0010\u0019R&\u0010Ï\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u0010\u0015\u001a\u0005\bÍ\u0001\u0010\u0017\"\u0005\bÎ\u0001\u0010\u0019R&\u0010Ó\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010\u0015\u001a\u0005\bÑ\u0001\u0010\u0017\"\u0005\bÒ\u0001\u0010\u0019R&\u0010Ö\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÔ\u0001\u0010\u0015\u001a\u0005\b¦\u0001\u0010\u0017\"\u0005\bÕ\u0001\u0010\u0019R&\u0010Ù\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b×\u0001\u0010\u0015\u001a\u0005\bÔ\u0001\u0010\u0017\"\u0005\bØ\u0001\u0010\u0019R&\u0010Ü\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÚ\u0001\u0010\u0015\u001a\u0005\bÈ\u0001\u0010\u0017\"\u0005\bÛ\u0001\u0010\u0019R&\u0010Þ\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010\u0015\u001a\u0005\b´\u0001\u0010\u0017\"\u0005\bÝ\u0001\u0010\u0019R&\u0010á\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bß\u0001\u0010\u0015\u001a\u0005\b×\u0001\u0010\u0017\"\u0005\bà\u0001\u0010\u0019R&\u0010ä\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bâ\u0001\u0010\u0015\u001a\u0005\b\u009a\u0001\u0010\u0017\"\u0005\bã\u0001\u0010\u0019R&\u0010ç\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bå\u0001\u0010\u0015\u001a\u0005\bÀ\u0001\u0010\u0017\"\u0005\bæ\u0001\u0010\u0019R&\u0010ê\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bè\u0001\u0010\u0015\u001a\u0005\b¸\u0001\u0010\u0017\"\u0005\bé\u0001\u0010\u0019R&\u0010í\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bë\u0001\u0010\u0015\u001a\u0005\bÄ\u0001\u0010\u0017\"\u0005\bì\u0001\u0010\u0019R&\u0010ð\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bî\u0001\u0010\u0015\u001a\u0005\b¼\u0001\u0010\u0017\"\u0005\bï\u0001\u0010\u0019R&\u0010ó\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bñ\u0001\u0010\u0015\u001a\u0005\bÐ\u0001\u0010\u0017\"\u0005\bò\u0001\u0010\u0019R&\u0010ö\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bô\u0001\u0010\u0015\u001a\u0005\bÚ\u0001\u0010\u0017\"\u0005\bõ\u0001\u0010\u0019R&\u0010ù\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b÷\u0001\u0010\u0015\u001a\u0005\b¢\u0001\u0010\u0017\"\u0005\bø\u0001\u0010\u0019R&\u0010ü\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bú\u0001\u0010\u0015\u001a\u0005\bÌ\u0001\u0010\u0017\"\u0005\bû\u0001\u0010\u0019R&\u0010ÿ\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bý\u0001\u0010\u0015\u001a\u0005\b°\u0001\u0010\u0017\"\u0005\bþ\u0001\u0010\u0019R%\u0010\u0082\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0080\u0002\u0010\u0015\u001a\u0004\b.\u0010\u0017\"\u0005\b\u0081\u0002\u0010\u0019R%\u0010\u0085\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0083\u0002\u0010\u0015\u001a\u0004\b*\u0010\u0017\"\u0005\b\u0084\u0002\u0010\u0019R%\u0010\u0088\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0086\u0002\u0010\u0015\u001a\u0004\bZ\u0010\u0017\"\u0005\b\u0087\u0002\u0010\u0019R%\u0010\u008b\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0089\u0002\u0010\u0015\u001a\u0004\bN\u0010\u0017\"\u0005\b\u008a\u0002\u0010\u0019R%\u0010\u008e\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u008c\u0002\u0010\u0015\u001a\u0004\b:\u0010\u0017\"\u0005\b\u008d\u0002\u0010\u0019R%\u0010\u0091\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u008f\u0002\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0005\b\u0090\u0002\u0010\u0019R%\u0010\u0094\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0092\u0002\u0010\u0015\u001a\u0004\bF\u0010\u0017\"\u0005\b\u0093\u0002\u0010\u0019R%\u0010\u0097\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0095\u0002\u0010\u0015\u001a\u0004\b>\u0010\u0017\"\u0005\b\u0096\u0002\u0010\u0019R%\u0010\u009a\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0098\u0002\u0010\u0015\u001a\u0004\bJ\u0010\u0017\"\u0005\b\u0099\u0002\u0010\u0019R%\u0010\u009d\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u009b\u0002\u0010\u0015\u001a\u0004\bB\u0010\u0017\"\u0005\b\u009c\u0002\u0010\u0019R%\u0010 \u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u009e\u0002\u0010\u0015\u001a\u0004\bV\u0010\u0017\"\u0005\b\u009f\u0002\u0010\u0019R%\u0010£\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b¡\u0002\u0010\u0015\u001a\u0004\b^\u0010\u0017\"\u0005\b¢\u0002\u0010\u0019R%\u0010¥\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÉ\u0001\u0010\u0015\u001a\u0004\b&\u0010\u0017\"\u0005\b¤\u0002\u0010\u0019R%\u0010§\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b½\u0001\u0010\u0015\u001a\u0004\bR\u0010\u0017\"\u0005\b¦\u0002\u0010\u0019R%\u0010©\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u008d\u0001\u0010\u0015\u001a\u0004\b6\u0010\u0017\"\u0005\b¨\u0002\u0010\u0019R%\u0010¬\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b[\u0010\u0015\u001a\u0005\bª\u0002\u0010\u0017\"\u0005\b«\u0002\u0010\u0019R&\u0010°\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0002\u0010\u0015\u001a\u0005\b®\u0002\u0010\u0017\"\u0005\b¯\u0002\u0010\u0019R&\u0010³\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÑ\u0001\u0010\u0015\u001a\u0005\b±\u0002\u0010\u0017\"\u0005\b²\u0002\u0010\u0019R&\u0010¶\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010\u0015\u001a\u0005\b´\u0002\u0010\u0017\"\u0005\bµ\u0002\u0010\u0019R&\u0010¹\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010\u0015\u001a\u0005\b·\u0002\u0010\u0017\"\u0005\b¸\u0002\u0010\u0019R&\u0010»\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¹\u0001\u0010\u0015\u001a\u0005\bô\u0001\u0010\u0017\"\u0005\bº\u0002\u0010\u0019R&\u0010½\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010\u0015\u001a\u0005\bñ\u0001\u0010\u0017\"\u0005\b¼\u0002\u0010\u0019R&\u0010¿\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bµ\u0001\u0010\u0015\u001a\u0005\b\u009b\u0002\u0010\u0017\"\u0005\b¾\u0002\u0010\u0019R&\u0010Á\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010\u0015\u001a\u0005\b\u008f\u0002\u0010\u0017\"\u0005\bÀ\u0002\u0010\u0019R&\u0010Ã\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010\u0015\u001a\u0005\bý\u0001\u0010\u0017\"\u0005\bÂ\u0002\u0010\u0019R&\u0010Å\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÍ\u0001\u0010\u0015\u001a\u0005\bß\u0001\u0010\u0017\"\u0005\bÄ\u0002\u0010\u0019R&\u0010Ç\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010\u0015\u001a\u0005\b\u009e\u0002\u0010\u0017\"\u0005\bÆ\u0002\u0010\u0019R&\u0010É\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010\u0015\u001a\u0005\b\u0086\u0002\u0010\u0017\"\u0005\bÈ\u0002\u0010\u0019R&\u0010Ë\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010\u0015\u001a\u0005\b\u0080\u0002\u0010\u0017\"\u0005\bÊ\u0002\u0010\u0019R&\u0010Í\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010\u0015\u001a\u0005\b\u0089\u0002\u0010\u0017\"\u0005\bÌ\u0002\u0010\u0019R&\u0010Ï\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÅ\u0001\u0010\u0015\u001a\u0005\b\u0083\u0002\u0010\u0017\"\u0005\bÎ\u0002\u0010\u0019R%\u0010Ñ\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b/\u0010\u0015\u001a\u0005\b\u0095\u0002\u0010\u0017\"\u0005\bÐ\u0002\u0010\u0019R%\u0010Ó\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010\u0015\u001a\u0005\b¡\u0002\u0010\u0017\"\u0005\bÒ\u0002\u0010\u0019R%\u0010Õ\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0016\u0010\u0015\u001a\u0005\bî\u0001\u0010\u0017\"\u0005\bÔ\u0002\u0010\u0019R&\u0010Ø\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÖ\u0002\u0010\u0015\u001a\u0005\b\u0092\u0002\u0010\u0017\"\u0005\b×\u0002\u0010\u0019R%\u0010Ú\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b+\u0010\u0015\u001a\u0005\bú\u0001\u0010\u0017\"\u0005\bÙ\u0002\u0010\u0019R%\u0010Ü\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b'\u0010\u0015\u001a\u0005\b\u0098\u0002\u0010\u0017\"\u0005\bÛ\u0002\u0010\u0019R%\u0010Þ\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b#\u0010\u0015\u001a\u0005\b\u008c\u0002\u0010\u0017\"\u0005\bÝ\u0002\u0010\u0019R%\u0010à\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bO\u0010\u0015\u001a\u0005\bè\u0001\u0010\u0017\"\u0005\bß\u0002\u0010\u0019R%\u0010â\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bS\u0010\u0015\u001a\u0005\bë\u0001\u0010\u0017\"\u0005\bá\u0002\u0010\u0019R%\u0010ä\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b3\u0010\u0015\u001a\u0005\bå\u0001\u0010\u0017\"\u0005\bã\u0002\u0010\u0019R%\u0010æ\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010\u0015\u001a\u0005\bâ\u0001\u0010\u0017\"\u0005\bå\u0002\u0010\u0019R,\u0010í\u0002\u001a\u0005\u0018\u00010ç\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bè\u0002\u0010é\u0002\u001a\u0006\bÖ\u0002\u0010ê\u0002\"\u0006\bë\u0002\u0010ì\u0002R+\u0010ï\u0002\u001a\u0005\u0018\u00010ç\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b?\u0010é\u0002\u001a\u0006\bè\u0002\u0010ê\u0002\"\u0006\bî\u0002\u0010ì\u0002R+\u0010õ\u0002\u001a\u0005\u0018\u00010ð\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bK\u0010ñ\u0002\u001a\u0006\b÷\u0001\u0010ò\u0002\"\u0006\bó\u0002\u0010ô\u0002R+\u0010÷\u0002\u001a\u0005\u0018\u00010ð\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b;\u0010ñ\u0002\u001a\u0006\b\u00ad\u0002\u0010ò\u0002\"\u0006\bö\u0002\u0010ô\u0002R*\u0010ù\u0002\u001a\u0005\u0018\u00010ð\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bG\u0010ñ\u0002\u001a\u0005\br\u0010ò\u0002\"\u0006\bø\u0002\u0010ô\u0002R*\u0010û\u0002\u001a\u0005\u0018\u00010ð\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b7\u0010ñ\u0002\u001a\u0005\b2\u0010ò\u0002\"\u0006\bú\u0002\u0010ô\u0002R+\u0010ý\u0002\u001a\u0005\u0018\u00010ð\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bC\u0010ñ\u0002\u001a\u0006\b¬\u0001\u0010ò\u0002\"\u0006\bü\u0002\u0010ô\u0002R*\u0010\u0083\u0003\u001a\u0005\u0018\u00010þ\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0005\u0010ÿ\u0002\u001a\u0005\bf\u0010\u0080\u0003\"\u0006\b\u0081\u0003\u0010\u0082\u0003R*\u0010\u0085\u0003\u001a\u0005\u0018\u00010þ\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010ÿ\u0002\u001a\u0005\b\"\u0010\u0080\u0003\"\u0006\b\u0084\u0003\u0010\u0082\u0003R,\u0010\u0088\u0003\u001a\u0005\u0018\u00010þ\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0003\u0010ÿ\u0002\u001a\u0006\b\u009e\u0001\u0010\u0080\u0003\"\u0006\b\u0087\u0003\u0010\u0082\u0003¨\u0006\u0089\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ee8;", "", "<init>", "()V", "", "m1", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "", "viewWidthPx", "viewHeightPx", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/dxd;II)V", "thresholdHandle", "softnessHandle", "morphRadiusHandle", "morphSignHandle", "colorHandle", "b", "(Lcom/oplus/aiunit/vision/dxd;IIIIIII)V", "n1", "I", "W0", "()I", "setPlainProgram", "(I)V", "plainProgram", "e1", "setSplitProgram", "splitProgram", "c", "V0", "setPlainPosHandle", "plainPosHandle", "d", "a1", "setPlainUvHandle", "plainUvHandle", "e", "Z0", "setPlainTexHandle", "plainTexHandle", "f", "Y0", "setPlainSampleMatrixHandle", "plainSampleMatrixHandle", "g", "U0", "setPlainAlphaHandle", "plainAlphaHandle", CmcdData.STREAMING_FORMAT_HLS, "d1", "setSplitPosHandle", "splitPosHandle", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k1", "setSplitUvHandle", "splitUvHandle", "j", "i1", "setSplitTexHandle", "splitTexHandle", "k", "g1", "setSplitSampleMatrixHandle", "splitSampleMatrixHandle", CmcdData.STREAM_TYPE_LIVE, "l1", "setSplitVerticalHalvesHandle", "splitVerticalHalvesHandle", CmcdData.OBJECT_TYPE_MANIFEST, "j1", "setSplitThresholdHandle", "splitThresholdHandle", "n", "h1", "setSplitSoftnessHandle", "splitSoftnessHandle", "o", "b1", "setSplitAlphaHandle", "splitAlphaHandle", TtmlNode.TAG_P, "c1", "setSplitContentTexelHandle", "splitContentTexelHandle", "q", "x", "setMaskedPlainProgram", "maskedPlainProgram", "r", "E0", "setMaskedSplitProgram", "maskedSplitProgram", CmcdData.STREAMING_FORMAT_SS, "P", "setMaskedSplitBgProgram", "maskedSplitBgProgram", "t", "w", "setMaskedPlainPosHandle", "maskedPlainPosHandle", "u", "setMaskedPlainUvHandle", "maskedPlainUvHandle", "v", UserInfo.SEX_FEMALE, "setMaskedPlainTexHandle", "maskedPlainTexHandle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "setMaskedPlainSampleMatrixHandle", "maskedPlainSampleMatrixHandle", "setMaskedPlainAlphaHandle", "maskedPlainAlphaHandle", "y", "D", "setMaskedPlainSlotMaskHandle", "maskedPlainSlotMaskHandle", "z", "B", "setMaskedPlainSlotFgMaskHandle", "maskedPlainSlotFgMaskHandle", ExifInterface.LONGITUDE_EAST, "setMaskedPlainSlotMaskModeHandle", "maskedPlainSlotMaskModeHandle", "C", "setMaskedPlainSlotFgMaskModeHandle", "maskedPlainSlotFgMaskModeHandle", "H", "setMaskedPlainTextureWindowModeHandle", "maskedPlainTextureWindowModeHandle", "J", "setMaskedPlainVisibleHandle", "maskedPlainVisibleHandle", "setMaskedPlainPanHandle", "maskedPlainPanHandle", "G", "setMaskedPlainTexMatrixHandle", "maskedPlainTexMatrixHandle", "setMaskedPlainRotationHandle", "maskedPlainRotationHandle", "D0", "setMaskedSplitPosHandle", "maskedSplitPosHandle", "R0", "setMaskedSplitUvHandle", "maskedSplitUvHandle", "N0", "setMaskedSplitTexHandle", "maskedSplitTexHandle", "K", "H0", "setMaskedSplitSampleMatrixHandle", "maskedSplitSampleMatrixHandle", "L", "S0", "setMaskedSplitVerticalHalvesHandle", "maskedSplitVerticalHalvesHandle", "M", "Q0", "setMaskedSplitThresholdHandle", "maskedSplitThresholdHandle", "N", "M0", "setMaskedSplitSoftnessHandle", "maskedSplitSoftnessHandle", UserInfo.SEX_OTHER, "setMaskedSplitAlphaHandle", "maskedSplitAlphaHandle", "d0", "setMaskedSplitContentTexelHandle", "maskedSplitContentTexelHandle", "Q", "K0", "setMaskedSplitSlotMaskHandle", "maskedSplitSlotMaskHandle", "R", "I0", "setMaskedSplitSlotFgMaskHandle", "maskedSplitSlotFgMaskHandle", "S", "L0", "setMaskedSplitSlotMaskModeHandle", "maskedSplitSlotMaskModeHandle", ExifInterface.GPS_DIRECTION_TRUE, "J0", "setMaskedSplitSlotFgMaskModeHandle", "maskedSplitSlotFgMaskModeHandle", "U", "C0", "setMaskedSplitPortraitBgSlotMaskHandle", "maskedSplitPortraitBgSlotMaskHandle", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "P0", "setMaskedSplitTextureWindowModeHandle", "maskedSplitTextureWindowModeHandle", ExifInterface.LONGITUDE_WEST, "T0", "setMaskedSplitVisibleHandle", "maskedSplitVisibleHandle", "X", "B0", "setMaskedSplitPanHandle", "maskedSplitPanHandle", "Y", "O0", "setMaskedSplitTexMatrixHandle", "maskedSplitTexMatrixHandle", "Z", "G0", "setMaskedSplitRotationHandle", "maskedSplitRotationHandle", "a0", "setMaskedSplitBgPosHandle", "maskedSplitBgPosHandle", "b0", "setMaskedSplitBgUvHandle", "maskedSplitBgUvHandle", "c0", "setMaskedSplitBgTexHandle", "maskedSplitBgTexHandle", "setMaskedSplitBgSampleMatrixHandle", "maskedSplitBgSampleMatrixHandle", "e0", "setMaskedSplitBgVerticalHalvesHandle", "maskedSplitBgVerticalHalvesHandle", "f0", "setMaskedSplitBgAlphaHandle", "maskedSplitBgAlphaHandle", "g0", "setMaskedSplitBgSlotMaskHandle", "maskedSplitBgSlotMaskHandle", "h0", "setMaskedSplitBgSlotFgMaskHandle", "maskedSplitBgSlotFgMaskHandle", "i0", "setMaskedSplitBgSlotMaskModeHandle", "maskedSplitBgSlotMaskModeHandle", "j0", "setMaskedSplitBgSlotFgMaskModeHandle", "maskedSplitBgSlotFgMaskModeHandle", "k0", "setMaskedSplitBgTextureWindowModeHandle", "maskedSplitBgTextureWindowModeHandle", "l0", "setMaskedSplitBgVisibleHandle", "maskedSplitBgVisibleHandle", "m0", "setMaskedSplitBgPanHandle", "maskedSplitBgPanHandle", "n0", "setMaskedSplitBgTexMatrixHandle", "maskedSplitBgTexMatrixHandle", "o0", "setMaskedSplitBgRotationHandle", "maskedSplitBgRotationHandle", "p0", "setMaskedOutlineProgram", "maskedOutlineProgram", "q0", "setMaskedOutlinePosHandle", "maskedOutlinePosHandle", "r0", "setMaskedOutlineUvHandle", "maskedOutlineUvHandle", "s0", "setMaskedOutlineTexHandle", "maskedOutlineTexHandle", "t0", "setMaskedOutlineSampleMatrixHandle", "maskedOutlineSampleMatrixHandle", "u0", "setMaskedOutlineAlphaHandle", "maskedOutlineAlphaHandle", "v0", "setMaskedOutlineSlotMaskHandle", "maskedOutlineSlotMaskHandle", "w0", "setMaskedOutlineSlotFgMaskHandle", "maskedOutlineSlotFgMaskHandle", "x0", "setMaskedOutlineSlotMaskModeHandle", "maskedOutlineSlotMaskModeHandle", "y0", "setMaskedOutlineSlotFgMaskModeHandle", "maskedOutlineSlotFgMaskModeHandle", "z0", "setMaskedOutlineTextureWindowModeHandle", "maskedOutlineTextureWindowModeHandle", "A0", "setMaskedOutlineVisibleHandle", "maskedOutlineVisibleHandle", "setMaskedOutlinePanHandle", "maskedOutlinePanHandle", "setMaskedOutlineTexMatrixHandle", "maskedOutlineTexMatrixHandle", "setMaskedOutlineRotationHandle", "maskedOutlineRotationHandle", "getMaskedOutlineThresholdHandle", "setMaskedOutlineThresholdHandle", "maskedOutlineThresholdHandle", "F0", "getMaskedOutlineSoftnessHandle", "setMaskedOutlineSoftnessHandle", "maskedOutlineSoftnessHandle", "getMaskedOutlineMorphRadiusHandle", "setMaskedOutlineMorphRadiusHandle", "maskedOutlineMorphRadiusHandle", "getMaskedOutlineMorphSignHandle", "setMaskedOutlineMorphSignHandle", "maskedOutlineMorphSignHandle", "getMaskedOutlineColorHandle", "setMaskedOutlineColorHandle", "maskedOutlineColorHandle", "setMaskedSplitOutlineLayerProgram", "maskedSplitOutlineLayerProgram", "setMaskedSplitOutlineLayerPosHandle", "maskedSplitOutlineLayerPosHandle", "setMaskedSplitOutlineLayerUvHandle", "maskedSplitOutlineLayerUvHandle", "setMaskedSplitOutlineLayerTexHandle", "maskedSplitOutlineLayerTexHandle", "setMaskedSplitOutlineLayerSampleMatrixHandle", "maskedSplitOutlineLayerSampleMatrixHandle", "setMaskedSplitOutlineLayerAlphaHandle", "maskedSplitOutlineLayerAlphaHandle", "setMaskedSplitOutlineLayerVerticalHalvesHandle", "maskedSplitOutlineLayerVerticalHalvesHandle", "setMaskedSplitOutlineLayerSlotMaskHandle", "maskedSplitOutlineLayerSlotMaskHandle", "setMaskedSplitOutlineLayerSlotFgMaskHandle", "maskedSplitOutlineLayerSlotFgMaskHandle", "setMaskedSplitOutlineLayerSlotMaskModeHandle", "maskedSplitOutlineLayerSlotMaskModeHandle", "setMaskedSplitOutlineLayerSlotFgMaskModeHandle", "maskedSplitOutlineLayerSlotFgMaskModeHandle", "setMaskedSplitOutlineLayerTextureWindowModeHandle", "maskedSplitOutlineLayerTextureWindowModeHandle", "setMaskedSplitOutlineLayerVisibleHandle", "maskedSplitOutlineLayerVisibleHandle", "setMaskedSplitOutlineLayerPanHandle", "maskedSplitOutlineLayerPanHandle", "X0", "setMaskedSplitOutlineLayerTexMatrixHandle", "maskedSplitOutlineLayerTexMatrixHandle", "setMaskedSplitOutlineLayerRotationHandle", "maskedSplitOutlineLayerRotationHandle", "setMaskedSplitOutlineLayerThresholdHandle", "maskedSplitOutlineLayerThresholdHandle", "setMaskedSplitOutlineLayerSoftnessHandle", "maskedSplitOutlineLayerSoftnessHandle", "setMaskedSplitOutlineLayerMorphRadiusHandle", "maskedSplitOutlineLayerMorphRadiusHandle", "setMaskedSplitOutlineLayerMorphSignHandle", "maskedSplitOutlineLayerMorphSignHandle", "setMaskedSplitOutlineLayerColorHandle", "maskedSplitOutlineLayerColorHandle", "setMaskedSplitOutlineLayerBgSlotMaskHandle", "maskedSplitOutlineLayerBgSlotMaskHandle", "Lcom/oplus/aiunit/vision/ee8$b;", "f1", "Lcom/oplus/aiunit/vision/ee8$b;", "()Lcom/oplus/aiunit/vision/ee8$b;", "setPlainRingHandles", "(Lcom/oplus/aiunit/vision/ee8$b;)V", "plainRingHandles", "setSplitRingHandles", "splitRingHandles", "Lcom/oplus/aiunit/vision/ee8$c;", "Lcom/oplus/aiunit/vision/ee8$c;", "()Lcom/oplus/aiunit/vision/ee8$c;", "setMaskedSplitOutlineLayerRingHandles", "(Lcom/oplus/aiunit/vision/ee8$c;)V", "maskedSplitOutlineLayerRingHandles", "setMaskedSplitRingHandles", "maskedSplitRingHandles", "setMaskedPlainRingPreviewHandles", "maskedPlainRingPreviewHandles", "setMaskedOutlineRingPreviewHandles", "maskedOutlineRingPreviewHandles", "setMaskedSplitBgRingPreviewHandles", "maskedSplitBgRingPreviewHandles", "Lcom/oplus/aiunit/vision/ee8$a;", "Lcom/oplus/aiunit/vision/ee8$a;", "()Lcom/oplus/aiunit/vision/ee8$a;", "setMaskedPlainMaskOutsideHandles", "(Lcom/oplus/aiunit/vision/ee8$a;)V", "maskedPlainMaskOutsideHandles", "setMaskedOutlineMaskOutsideHandles", "maskedOutlineMaskOutsideHandles", "o1", "setMaskedSplitBgMaskOutsideHandles", "maskedSplitBgMaskOutsideHandles", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ee8 {

    /* renamed from: A, reason: from kotlin metadata */
    public int maskedPlainSlotMaskModeHandle;

    /* renamed from: A0, reason: from kotlin metadata */
    public int maskedOutlineVisibleHandle;

    /* renamed from: B, reason: from kotlin metadata */
    public int maskedPlainSlotFgMaskModeHandle;

    /* renamed from: B0, reason: from kotlin metadata */
    public int maskedOutlinePanHandle;

    /* renamed from: C, reason: from kotlin metadata */
    public int maskedPlainTextureWindowModeHandle;

    /* renamed from: C0, reason: from kotlin metadata */
    public int maskedOutlineTexMatrixHandle;

    /* renamed from: D, reason: from kotlin metadata */
    public int maskedPlainVisibleHandle;

    /* renamed from: D0, reason: from kotlin metadata */
    public int maskedOutlineRotationHandle;

    /* renamed from: E, reason: from kotlin metadata */
    public int maskedPlainPanHandle;

    /* renamed from: E0, reason: from kotlin metadata */
    public int maskedOutlineThresholdHandle;

    /* renamed from: F, reason: from kotlin metadata */
    public int maskedPlainTexMatrixHandle;

    /* renamed from: F0, reason: from kotlin metadata */
    public int maskedOutlineSoftnessHandle;

    /* renamed from: G, reason: from kotlin metadata */
    public int maskedPlainRotationHandle;

    /* renamed from: G0, reason: from kotlin metadata */
    public int maskedOutlineMorphRadiusHandle;

    /* renamed from: H, reason: from kotlin metadata */
    public int maskedSplitPosHandle;

    /* renamed from: H0, reason: from kotlin metadata */
    public int maskedOutlineMorphSignHandle;

    /* renamed from: I, reason: from kotlin metadata */
    public int maskedSplitUvHandle;

    /* renamed from: I0, reason: from kotlin metadata */
    public int maskedOutlineColorHandle;

    /* renamed from: J, reason: from kotlin metadata */
    public int maskedSplitTexHandle;

    /* renamed from: J0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerProgram;

    /* renamed from: K, reason: from kotlin metadata */
    public int maskedSplitSampleMatrixHandle;

    /* renamed from: K0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerPosHandle;

    /* renamed from: L, reason: from kotlin metadata */
    public int maskedSplitVerticalHalvesHandle;

    /* renamed from: L0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerUvHandle;

    /* renamed from: M, reason: from kotlin metadata */
    public int maskedSplitThresholdHandle;

    /* renamed from: M0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerTexHandle;

    /* renamed from: N, reason: from kotlin metadata */
    public int maskedSplitSoftnessHandle;

    /* renamed from: N0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerSampleMatrixHandle;

    /* renamed from: O, reason: from kotlin metadata */
    public int maskedSplitAlphaHandle;

    /* renamed from: O0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerAlphaHandle;

    /* renamed from: P, reason: from kotlin metadata */
    public int maskedSplitContentTexelHandle;

    /* renamed from: P0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerVerticalHalvesHandle;

    /* renamed from: Q, reason: from kotlin metadata */
    public int maskedSplitSlotMaskHandle;

    /* renamed from: Q0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerSlotMaskHandle;

    /* renamed from: R, reason: from kotlin metadata */
    public int maskedSplitSlotFgMaskHandle;

    /* renamed from: R0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerSlotFgMaskHandle;

    /* renamed from: S, reason: from kotlin metadata */
    public int maskedSplitSlotMaskModeHandle;

    /* renamed from: S0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerSlotMaskModeHandle;

    /* renamed from: T, reason: from kotlin metadata */
    public int maskedSplitSlotFgMaskModeHandle;

    /* renamed from: T0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerSlotFgMaskModeHandle;

    /* renamed from: U, reason: from kotlin metadata */
    public int maskedSplitPortraitBgSlotMaskHandle;

    /* renamed from: U0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerTextureWindowModeHandle;

    /* renamed from: V, reason: from kotlin metadata */
    public int maskedSplitTextureWindowModeHandle;

    /* renamed from: V0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerVisibleHandle;

    /* renamed from: W, reason: from kotlin metadata */
    public int maskedSplitVisibleHandle;

    /* renamed from: W0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerPanHandle;

    /* renamed from: X, reason: from kotlin metadata */
    public int maskedSplitPanHandle;

    /* renamed from: X0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerTexMatrixHandle;

    /* renamed from: Y, reason: from kotlin metadata */
    public int maskedSplitTexMatrixHandle;

    /* renamed from: Y0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerRotationHandle;

    /* renamed from: Z, reason: from kotlin metadata */
    public int maskedSplitRotationHandle;

    /* renamed from: Z0, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerThresholdHandle;

    /* renamed from: a, reason: from kotlin metadata */
    public int plainProgram;

    /* renamed from: a0, reason: from kotlin metadata */
    public int maskedSplitBgPosHandle;

    /* renamed from: a1, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerSoftnessHandle;

    /* renamed from: b, reason: from kotlin metadata */
    public int splitProgram;

    /* renamed from: b0, reason: from kotlin metadata */
    public int maskedSplitBgUvHandle;

    /* renamed from: b1, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerMorphRadiusHandle;

    /* renamed from: c, reason: from kotlin metadata */
    public int plainPosHandle;

    /* renamed from: c0, reason: from kotlin metadata */
    public int maskedSplitBgTexHandle;

    /* renamed from: c1, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerMorphSignHandle;

    /* renamed from: d, reason: from kotlin metadata */
    public int plainUvHandle;

    /* renamed from: d0, reason: from kotlin metadata */
    public int maskedSplitBgSampleMatrixHandle;

    /* renamed from: d1, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerColorHandle;

    /* renamed from: e, reason: from kotlin metadata */
    public int plainTexHandle;

    /* renamed from: e0, reason: from kotlin metadata */
    public int maskedSplitBgVerticalHalvesHandle;

    /* renamed from: e1, reason: from kotlin metadata */
    public int maskedSplitOutlineLayerBgSlotMaskHandle;

    /* renamed from: f, reason: from kotlin metadata */
    public int plainSampleMatrixHandle;

    /* renamed from: f0, reason: from kotlin metadata */
    public int maskedSplitBgAlphaHandle;

    /* renamed from: f1, reason: from kotlin metadata */
    @Nullable
    public OverlayRingHandles plainRingHandles;

    /* renamed from: g, reason: from kotlin metadata */
    public int plainAlphaHandle;

    /* renamed from: g0, reason: from kotlin metadata */
    public int maskedSplitBgSlotMaskHandle;

    /* renamed from: g1, reason: from kotlin metadata */
    @Nullable
    public OverlayRingHandles splitRingHandles;

    /* renamed from: h, reason: from kotlin metadata */
    public int splitPosHandle;

    /* renamed from: h0, reason: from kotlin metadata */
    public int maskedSplitBgSlotFgMaskHandle;

    /* renamed from: h1, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public OverlayRingPreviewHandles maskedSplitOutlineLayerRingHandles;

    /* renamed from: i, reason: from kotlin metadata */
    public int splitUvHandle;

    /* renamed from: i0, reason: from kotlin metadata */
    public int maskedSplitBgSlotMaskModeHandle;

    /* renamed from: i1, reason: from kotlin metadata */
    @Nullable
    public OverlayRingPreviewHandles maskedSplitRingHandles;

    /* renamed from: j, reason: from kotlin metadata */
    public int splitTexHandle;

    /* renamed from: j0, reason: from kotlin metadata */
    public int maskedSplitBgSlotFgMaskModeHandle;

    /* renamed from: j1, reason: from kotlin metadata */
    @Nullable
    public OverlayRingPreviewHandles maskedPlainRingPreviewHandles;

    /* renamed from: k, reason: from kotlin metadata */
    public int splitSampleMatrixHandle;

    /* renamed from: k0, reason: from kotlin metadata */
    public int maskedSplitBgTextureWindowModeHandle;

    /* renamed from: k1, reason: from kotlin metadata */
    @Nullable
    public OverlayRingPreviewHandles maskedOutlineRingPreviewHandles;

    /* renamed from: l, reason: from kotlin metadata */
    public int splitVerticalHalvesHandle;

    /* renamed from: l0, reason: from kotlin metadata */
    public int maskedSplitBgVisibleHandle;

    /* renamed from: l1, reason: from kotlin metadata */
    @Nullable
    public OverlayRingPreviewHandles maskedSplitBgRingPreviewHandles;

    /* renamed from: m, reason: from kotlin metadata */
    public int splitThresholdHandle;

    /* renamed from: m0, reason: from kotlin metadata */
    public int maskedSplitBgPanHandle;

    /* renamed from: m1, reason: from kotlin metadata */
    @Nullable
    public OverlayMaskOutsideHandles maskedPlainMaskOutsideHandles;

    /* renamed from: n, reason: from kotlin metadata */
    public int splitSoftnessHandle;

    /* renamed from: n0, reason: from kotlin metadata */
    public int maskedSplitBgTexMatrixHandle;

    /* renamed from: n1, reason: from kotlin metadata */
    @Nullable
    public OverlayMaskOutsideHandles maskedOutlineMaskOutsideHandles;

    /* renamed from: o, reason: from kotlin metadata */
    public int splitAlphaHandle;

    /* renamed from: o0, reason: from kotlin metadata */
    public int maskedSplitBgRotationHandle;

    /* renamed from: o1, reason: from kotlin metadata */
    @Nullable
    public OverlayMaskOutsideHandles maskedSplitBgMaskOutsideHandles;

    /* renamed from: p, reason: from kotlin metadata */
    public int splitContentTexelHandle;

    /* renamed from: p0, reason: from kotlin metadata */
    public int maskedOutlineProgram;

    /* renamed from: q, reason: from kotlin metadata */
    public int maskedPlainProgram;

    /* renamed from: q0, reason: from kotlin metadata */
    public int maskedOutlinePosHandle;

    /* renamed from: r, reason: from kotlin metadata */
    public int maskedSplitProgram;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public int maskedOutlineUvHandle;

    /* renamed from: s, reason: from kotlin metadata */
    public int maskedSplitBgProgram;

    /* renamed from: s0, reason: from kotlin metadata */
    public int maskedOutlineTexHandle;

    /* renamed from: t, reason: from kotlin metadata */
    public int maskedPlainPosHandle;

    /* renamed from: t0, reason: from kotlin metadata */
    public int maskedOutlineSampleMatrixHandle;

    /* renamed from: u, reason: from kotlin metadata */
    public int maskedPlainUvHandle;

    /* renamed from: u0, reason: from kotlin metadata */
    public int maskedOutlineAlphaHandle;

    /* renamed from: v, reason: from kotlin metadata */
    public int maskedPlainTexHandle;

    /* renamed from: v0, reason: from kotlin metadata */
    public int maskedOutlineSlotMaskHandle;

    /* renamed from: w, reason: from kotlin metadata */
    public int maskedPlainSampleMatrixHandle;

    /* renamed from: w0, reason: from kotlin metadata */
    public int maskedOutlineSlotFgMaskHandle;

    /* renamed from: x, reason: from kotlin metadata */
    public int maskedPlainAlphaHandle;

    /* renamed from: x0, reason: from kotlin metadata */
    public int maskedOutlineSlotMaskModeHandle;

    /* renamed from: y, reason: from kotlin metadata */
    public int maskedPlainSlotMaskHandle;

    /* renamed from: y0, reason: from kotlin metadata */
    public int maskedOutlineSlotFgMaskModeHandle;

    /* renamed from: z, reason: from kotlin metadata */
    public int maskedPlainSlotFgMaskHandle;

    /* renamed from: z0, reason: from kotlin metadata */
    public int maskedOutlineTextureWindowModeHandle;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0012B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u0015R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ee8$a;", "", "", "opaque", "videoAlpha", "skipOutside", "opaqueInside", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "setOpaque", "(I)V", "b", "d", "setVideoAlpha", "c", "setSkipOutside", "setOpaqueInside", "e", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ee8$a, reason: from toString */
    public static final /* data */ class OverlayMaskOutsideHandles {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int opaque;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int videoAlpha;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int skipOutside;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public int opaqueInside;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ee8$a$a;", "", "<init>", "()V", "", "program", "Lcom/oplus/aiunit/vision/ee8$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/ee8$a;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.ee8$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final OverlayMaskOutsideHandles a(int program) {
                return new OverlayMaskOutsideHandles(GLES20.glGetUniformLocation(program, "uOpaqueMaskOutside"), GLES20.glGetUniformLocation(program, "uMaskOutsideVideoAlpha"), GLES20.glGetUniformLocation(program, "uSkipSlotOutsidePreview"), GLES20.glGetUniformLocation(program, "uOpaqueInsideSlotMask"));
            }

            public Companion() {
            }
        }

        public OverlayMaskOutsideHandles() {
            this(0, 0, 0, 0, 15, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getOpaque() {
            return this.opaque;
        }

        /* renamed from: b, reason: from getter */
        public final int getOpaqueInside() {
            return this.opaqueInside;
        }

        /* renamed from: c, reason: from getter */
        public final int getSkipOutside() {
            return this.skipOutside;
        }

        /* renamed from: d, reason: from getter */
        public final int getVideoAlpha() {
            return this.videoAlpha;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OverlayMaskOutsideHandles)) {
                return false;
            }
            OverlayMaskOutsideHandles overlayMaskOutsideHandles = (OverlayMaskOutsideHandles) other;
            return this.opaque == overlayMaskOutsideHandles.opaque && this.videoAlpha == overlayMaskOutsideHandles.videoAlpha && this.skipOutside == overlayMaskOutsideHandles.skipOutside && this.opaqueInside == overlayMaskOutsideHandles.opaqueInside;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.opaque) * 31) + Integer.hashCode(this.videoAlpha)) * 31) + Integer.hashCode(this.skipOutside)) * 31) + Integer.hashCode(this.opaqueInside);
        }

        @NotNull
        public String toString() {
            return "OverlayMaskOutsideHandles(opaque=" + this.opaque + ", videoAlpha=" + this.videoAlpha + ", skipOutside=" + this.skipOutside + ", opaqueInside=" + this.opaqueInside + ")";
        }

        public OverlayMaskOutsideHandles(int i, int i2, int i3, int i4) {
            this.opaque = i;
            this.videoAlpha = i2;
            this.skipOutside = i3;
            this.opaqueInside = i4;
        }

        public /* synthetic */ OverlayMaskOutsideHandles(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? -1 : i2, (i5 & 4) != 0 ? -1 : i3, (i5 & 8) != 0 ? -1 : i4);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/ee8$b;", "", "", "active", "bBounds", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "setActive", "(I)V", "b", "setBBounds", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ee8$b, reason: from toString */
    public static final /* data */ class OverlayRingHandles {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int active;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int bBounds;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ee8$b$a;", "", "<init>", "()V", "", "program", "Lcom/oplus/aiunit/vision/ee8$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/ee8$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.ee8$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final OverlayRingHandles a(int program) {
                return new OverlayRingHandles(GLES20.glGetUniformLocation(program, "uRingActive"), GLES20.glGetUniformLocation(program, "uRingBBounds"));
            }

            public Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OverlayRingHandles() {
            int i = 0;
            this(i, i, 3, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getActive() {
            return this.active;
        }

        /* renamed from: b, reason: from getter */
        public final int getBBounds() {
            return this.bBounds;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OverlayRingHandles)) {
                return false;
            }
            OverlayRingHandles overlayRingHandles = (OverlayRingHandles) other;
            return this.active == overlayRingHandles.active && this.bBounds == overlayRingHandles.bBounds;
        }

        public int hashCode() {
            return (Integer.hashCode(this.active) * 31) + Integer.hashCode(this.bBounds);
        }

        @NotNull
        public String toString() {
            return "OverlayRingHandles(active=" + this.active + ", bBounds=" + this.bBounds + ")";
        }

        public OverlayRingHandles(int i, int i2) {
            this.active = i;
            this.bBounds = i2;
        }

        public /* synthetic */ OverlayRingHandles(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001\u0016BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001d\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0017\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0019R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0019R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b\"\u0010\u0011\"\u0004\b&\u0010\u0019R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0017\u001a\u0004\b%\u0010\u0011\"\u0004\b'\u0010\u0019¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/ee8$c;", "", "", "active", "bBounds", "alpha", "contentCenterPx", "contentSizePx", "shapeMode", "cornerRadius", "shapeMask", "<init>", "(IIIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "setActive", "(I)V", "b", "c", "setBBounds", "setAlpha", "d", "setContentCenterPx", "e", "setContentSizePx", "f", CmcdData.STREAMING_FORMAT_HLS, "setShapeMode", "g", "setCornerRadius", "setShapeMask", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ee8$c, reason: from toString */
    public static final /* data */ class OverlayRingPreviewHandles {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int active;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int bBounds;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int alpha;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public int contentCenterPx;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public int contentSizePx;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public int shapeMode;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public int cornerRadius;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public int shapeMask;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ee8$c$a;", "", "<init>", "()V", "", "program", "Lcom/oplus/aiunit/vision/ee8$c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/ee8$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.ee8$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final OverlayRingPreviewHandles a(int program) {
                return new OverlayRingPreviewHandles(GLES20.glGetUniformLocation(program, "uRingActive"), GLES20.glGetUniformLocation(program, "uRingBBounds"), GLES20.glGetUniformLocation(program, "uRingAlpha"), GLES20.glGetUniformLocation(program, "uRingContentCenterPx"), GLES20.glGetUniformLocation(program, "uRingContentSizePx"), GLES20.glGetUniformLocation(program, "uShapeMode"), GLES20.glGetUniformLocation(program, "uCornerRadiusPx"), GLES20.glGetUniformLocation(program, "uShapeMask"));
            }

            public Companion() {
            }
        }

        public OverlayRingPreviewHandles() {
            this(0, 0, 0, 0, 0, 0, 0, 0, 255, null);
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

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OverlayRingPreviewHandles)) {
                return false;
            }
            OverlayRingPreviewHandles overlayRingPreviewHandles = (OverlayRingPreviewHandles) other;
            return this.active == overlayRingPreviewHandles.active && this.bBounds == overlayRingPreviewHandles.bBounds && this.alpha == overlayRingPreviewHandles.alpha && this.contentCenterPx == overlayRingPreviewHandles.contentCenterPx && this.contentSizePx == overlayRingPreviewHandles.contentSizePx && this.shapeMode == overlayRingPreviewHandles.shapeMode && this.cornerRadius == overlayRingPreviewHandles.cornerRadius && this.shapeMask == overlayRingPreviewHandles.shapeMask;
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

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.active) * 31) + Integer.hashCode(this.bBounds)) * 31) + Integer.hashCode(this.alpha)) * 31) + Integer.hashCode(this.contentCenterPx)) * 31) + Integer.hashCode(this.contentSizePx)) * 31) + Integer.hashCode(this.shapeMode)) * 31) + Integer.hashCode(this.cornerRadius)) * 31) + Integer.hashCode(this.shapeMask);
        }

        @NotNull
        public String toString() {
            return "OverlayRingPreviewHandles(active=" + this.active + ", bBounds=" + this.bBounds + ", alpha=" + this.alpha + ", contentCenterPx=" + this.contentCenterPx + ", contentSizePx=" + this.contentSizePx + ", shapeMode=" + this.shapeMode + ", cornerRadius=" + this.cornerRadius + ", shapeMask=" + this.shapeMask + ")";
        }

        public OverlayRingPreviewHandles(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.active = i;
            this.bBounds = i2;
            this.alpha = i3;
            this.contentCenterPx = i4;
            this.contentSizePx = i5;
            this.shapeMode = i6;
            this.cornerRadius = i7;
            this.shapeMask = i8;
        }

        public /* synthetic */ OverlayRingPreviewHandles(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? -1 : i, (i9 & 2) != 0 ? -1 : i2, (i9 & 4) != 0 ? -1 : i3, (i9 & 8) != 0 ? -1 : i4, (i9 & 16) != 0 ? -1 : i5, (i9 & 32) != 0 ? -1 : i6, (i9 & 64) != 0 ? -1 : i7, (i9 & 128) != 0 ? -1 : i8);
        }
    }

    /* renamed from: A, reason: from getter */
    public final int getMaskedPlainSampleMatrixHandle() {
        return this.maskedPlainSampleMatrixHandle;
    }

    /* renamed from: A0, reason: from getter */
    public final int getMaskedSplitOutlineLayerVisibleHandle() {
        return this.maskedSplitOutlineLayerVisibleHandle;
    }

    /* renamed from: B, reason: from getter */
    public final int getMaskedPlainSlotFgMaskHandle() {
        return this.maskedPlainSlotFgMaskHandle;
    }

    /* renamed from: B0, reason: from getter */
    public final int getMaskedSplitPanHandle() {
        return this.maskedSplitPanHandle;
    }

    /* renamed from: C, reason: from getter */
    public final int getMaskedPlainSlotFgMaskModeHandle() {
        return this.maskedPlainSlotFgMaskModeHandle;
    }

    /* renamed from: C0, reason: from getter */
    public final int getMaskedSplitPortraitBgSlotMaskHandle() {
        return this.maskedSplitPortraitBgSlotMaskHandle;
    }

    /* renamed from: D, reason: from getter */
    public final int getMaskedPlainSlotMaskHandle() {
        return this.maskedPlainSlotMaskHandle;
    }

    /* renamed from: D0, reason: from getter */
    public final int getMaskedSplitPosHandle() {
        return this.maskedSplitPosHandle;
    }

    /* renamed from: E, reason: from getter */
    public final int getMaskedPlainSlotMaskModeHandle() {
        return this.maskedPlainSlotMaskModeHandle;
    }

    /* renamed from: E0, reason: from getter */
    public final int getMaskedSplitProgram() {
        return this.maskedSplitProgram;
    }

    /* renamed from: F, reason: from getter */
    public final int getMaskedPlainTexHandle() {
        return this.maskedPlainTexHandle;
    }

    @Nullable
    /* renamed from: F0, reason: from getter */
    public final OverlayRingPreviewHandles getMaskedSplitRingHandles() {
        return this.maskedSplitRingHandles;
    }

    /* renamed from: G, reason: from getter */
    public final int getMaskedPlainTexMatrixHandle() {
        return this.maskedPlainTexMatrixHandle;
    }

    /* renamed from: G0, reason: from getter */
    public final int getMaskedSplitRotationHandle() {
        return this.maskedSplitRotationHandle;
    }

    /* renamed from: H, reason: from getter */
    public final int getMaskedPlainTextureWindowModeHandle() {
        return this.maskedPlainTextureWindowModeHandle;
    }

    /* renamed from: H0, reason: from getter */
    public final int getMaskedSplitSampleMatrixHandle() {
        return this.maskedSplitSampleMatrixHandle;
    }

    /* renamed from: I, reason: from getter */
    public final int getMaskedPlainUvHandle() {
        return this.maskedPlainUvHandle;
    }

    /* renamed from: I0, reason: from getter */
    public final int getMaskedSplitSlotFgMaskHandle() {
        return this.maskedSplitSlotFgMaskHandle;
    }

    /* renamed from: J, reason: from getter */
    public final int getMaskedPlainVisibleHandle() {
        return this.maskedPlainVisibleHandle;
    }

    /* renamed from: J0, reason: from getter */
    public final int getMaskedSplitSlotFgMaskModeHandle() {
        return this.maskedSplitSlotFgMaskModeHandle;
    }

    /* renamed from: K, reason: from getter */
    public final int getMaskedSplitAlphaHandle() {
        return this.maskedSplitAlphaHandle;
    }

    /* renamed from: K0, reason: from getter */
    public final int getMaskedSplitSlotMaskHandle() {
        return this.maskedSplitSlotMaskHandle;
    }

    /* renamed from: L, reason: from getter */
    public final int getMaskedSplitBgAlphaHandle() {
        return this.maskedSplitBgAlphaHandle;
    }

    /* renamed from: L0, reason: from getter */
    public final int getMaskedSplitSlotMaskModeHandle() {
        return this.maskedSplitSlotMaskModeHandle;
    }

    @Nullable
    /* renamed from: M, reason: from getter */
    public final OverlayMaskOutsideHandles getMaskedSplitBgMaskOutsideHandles() {
        return this.maskedSplitBgMaskOutsideHandles;
    }

    /* renamed from: M0, reason: from getter */
    public final int getMaskedSplitSoftnessHandle() {
        return this.maskedSplitSoftnessHandle;
    }

    /* renamed from: N, reason: from getter */
    public final int getMaskedSplitBgPanHandle() {
        return this.maskedSplitBgPanHandle;
    }

    /* renamed from: N0, reason: from getter */
    public final int getMaskedSplitTexHandle() {
        return this.maskedSplitTexHandle;
    }

    /* renamed from: O, reason: from getter */
    public final int getMaskedSplitBgPosHandle() {
        return this.maskedSplitBgPosHandle;
    }

    /* renamed from: O0, reason: from getter */
    public final int getMaskedSplitTexMatrixHandle() {
        return this.maskedSplitTexMatrixHandle;
    }

    /* renamed from: P, reason: from getter */
    public final int getMaskedSplitBgProgram() {
        return this.maskedSplitBgProgram;
    }

    /* renamed from: P0, reason: from getter */
    public final int getMaskedSplitTextureWindowModeHandle() {
        return this.maskedSplitTextureWindowModeHandle;
    }

    @Nullable
    /* renamed from: Q, reason: from getter */
    public final OverlayRingPreviewHandles getMaskedSplitBgRingPreviewHandles() {
        return this.maskedSplitBgRingPreviewHandles;
    }

    /* renamed from: Q0, reason: from getter */
    public final int getMaskedSplitThresholdHandle() {
        return this.maskedSplitThresholdHandle;
    }

    /* renamed from: R, reason: from getter */
    public final int getMaskedSplitBgRotationHandle() {
        return this.maskedSplitBgRotationHandle;
    }

    /* renamed from: R0, reason: from getter */
    public final int getMaskedSplitUvHandle() {
        return this.maskedSplitUvHandle;
    }

    /* renamed from: S, reason: from getter */
    public final int getMaskedSplitBgSampleMatrixHandle() {
        return this.maskedSplitBgSampleMatrixHandle;
    }

    /* renamed from: S0, reason: from getter */
    public final int getMaskedSplitVerticalHalvesHandle() {
        return this.maskedSplitVerticalHalvesHandle;
    }

    /* renamed from: T, reason: from getter */
    public final int getMaskedSplitBgSlotFgMaskHandle() {
        return this.maskedSplitBgSlotFgMaskHandle;
    }

    /* renamed from: T0, reason: from getter */
    public final int getMaskedSplitVisibleHandle() {
        return this.maskedSplitVisibleHandle;
    }

    /* renamed from: U, reason: from getter */
    public final int getMaskedSplitBgSlotFgMaskModeHandle() {
        return this.maskedSplitBgSlotFgMaskModeHandle;
    }

    /* renamed from: U0, reason: from getter */
    public final int getPlainAlphaHandle() {
        return this.plainAlphaHandle;
    }

    /* renamed from: V, reason: from getter */
    public final int getMaskedSplitBgSlotMaskHandle() {
        return this.maskedSplitBgSlotMaskHandle;
    }

    /* renamed from: V0, reason: from getter */
    public final int getPlainPosHandle() {
        return this.plainPosHandle;
    }

    /* renamed from: W, reason: from getter */
    public final int getMaskedSplitBgSlotMaskModeHandle() {
        return this.maskedSplitBgSlotMaskModeHandle;
    }

    /* renamed from: W0, reason: from getter */
    public final int getPlainProgram() {
        return this.plainProgram;
    }

    /* renamed from: X, reason: from getter */
    public final int getMaskedSplitBgTexHandle() {
        return this.maskedSplitBgTexHandle;
    }

    @Nullable
    /* renamed from: X0, reason: from getter */
    public final OverlayRingHandles getPlainRingHandles() {
        return this.plainRingHandles;
    }

    /* renamed from: Y, reason: from getter */
    public final int getMaskedSplitBgTexMatrixHandle() {
        return this.maskedSplitBgTexMatrixHandle;
    }

    /* renamed from: Y0, reason: from getter */
    public final int getPlainSampleMatrixHandle() {
        return this.plainSampleMatrixHandle;
    }

    /* renamed from: Z, reason: from getter */
    public final int getMaskedSplitBgTextureWindowModeHandle() {
        return this.maskedSplitBgTextureWindowModeHandle;
    }

    /* renamed from: Z0, reason: from getter */
    public final int getPlainTexHandle() {
        return this.plainTexHandle;
    }

    public final void a(@NotNull OutlineMaskParams params, int viewWidthPx, int viewHeightPx) {
        Intrinsics.checkNotNullParameter(params, "params");
        b(params, viewWidthPx, viewHeightPx, this.maskedOutlineThresholdHandle, this.maskedOutlineSoftnessHandle, this.maskedOutlineMorphRadiusHandle, this.maskedOutlineMorphSignHandle, this.maskedOutlineColorHandle);
    }

    /* renamed from: a0, reason: from getter */
    public final int getMaskedSplitBgUvHandle() {
        return this.maskedSplitBgUvHandle;
    }

    /* renamed from: a1, reason: from getter */
    public final int getPlainUvHandle() {
        return this.plainUvHandle;
    }

    public final void b(@NotNull OutlineMaskParams params, int viewWidthPx, int viewHeightPx, int thresholdHandle, int softnessHandle, int morphRadiusHandle, int morphSignHandle, int colorHandle) {
        Intrinsics.checkNotNullParameter(params, "params");
        GLES20.glUniform1f(thresholdHandle, params.getThreshold());
        GLES20.glUniform1f(softnessHandle, params.getSoftness());
        float fCoerceAtLeast = RangesKt.coerceAtLeast(viewWidthPx, 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(viewHeightPx, 1);
        float fMax = Math.max(params.e(), 8.0f);
        GLES20.glUniform2f(morphRadiusHandle, fMax / fCoerceAtLeast, fMax / fCoerceAtLeast2);
        GLES20.glUniform1f(morphSignHandle, 1.0f);
        GLES20.glUniform4f(colorHandle, ((params.getColorArgb() >>> 16) & 255) / 255.0f, ((params.getColorArgb() >>> 8) & 255) / 255.0f, (params.getColorArgb() & 255) / 255.0f, ((params.getColorArgb() >>> 24) & 255) / 255.0f);
    }

    /* renamed from: b0, reason: from getter */
    public final int getMaskedSplitBgVerticalHalvesHandle() {
        return this.maskedSplitBgVerticalHalvesHandle;
    }

    /* renamed from: b1, reason: from getter */
    public final int getSplitAlphaHandle() {
        return this.splitAlphaHandle;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaskedOutlineAlphaHandle() {
        return this.maskedOutlineAlphaHandle;
    }

    /* renamed from: c0, reason: from getter */
    public final int getMaskedSplitBgVisibleHandle() {
        return this.maskedSplitBgVisibleHandle;
    }

    /* renamed from: c1, reason: from getter */
    public final int getSplitContentTexelHandle() {
        return this.splitContentTexelHandle;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final OverlayMaskOutsideHandles getMaskedOutlineMaskOutsideHandles() {
        return this.maskedOutlineMaskOutsideHandles;
    }

    /* renamed from: d0, reason: from getter */
    public final int getMaskedSplitContentTexelHandle() {
        return this.maskedSplitContentTexelHandle;
    }

    /* renamed from: d1, reason: from getter */
    public final int getSplitPosHandle() {
        return this.splitPosHandle;
    }

    /* renamed from: e, reason: from getter */
    public final int getMaskedOutlinePanHandle() {
        return this.maskedOutlinePanHandle;
    }

    /* renamed from: e0, reason: from getter */
    public final int getMaskedSplitOutlineLayerAlphaHandle() {
        return this.maskedSplitOutlineLayerAlphaHandle;
    }

    /* renamed from: e1, reason: from getter */
    public final int getSplitProgram() {
        return this.splitProgram;
    }

    /* renamed from: f, reason: from getter */
    public final int getMaskedOutlinePosHandle() {
        return this.maskedOutlinePosHandle;
    }

    /* renamed from: f0, reason: from getter */
    public final int getMaskedSplitOutlineLayerBgSlotMaskHandle() {
        return this.maskedSplitOutlineLayerBgSlotMaskHandle;
    }

    @Nullable
    /* renamed from: f1, reason: from getter */
    public final OverlayRingHandles getSplitRingHandles() {
        return this.splitRingHandles;
    }

    /* renamed from: g, reason: from getter */
    public final int getMaskedOutlineProgram() {
        return this.maskedOutlineProgram;
    }

    /* renamed from: g0, reason: from getter */
    public final int getMaskedSplitOutlineLayerColorHandle() {
        return this.maskedSplitOutlineLayerColorHandle;
    }

    /* renamed from: g1, reason: from getter */
    public final int getSplitSampleMatrixHandle() {
        return this.splitSampleMatrixHandle;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final OverlayRingPreviewHandles getMaskedOutlineRingPreviewHandles() {
        return this.maskedOutlineRingPreviewHandles;
    }

    /* renamed from: h0, reason: from getter */
    public final int getMaskedSplitOutlineLayerMorphRadiusHandle() {
        return this.maskedSplitOutlineLayerMorphRadiusHandle;
    }

    /* renamed from: h1, reason: from getter */
    public final int getSplitSoftnessHandle() {
        return this.splitSoftnessHandle;
    }

    /* renamed from: i, reason: from getter */
    public final int getMaskedOutlineRotationHandle() {
        return this.maskedOutlineRotationHandle;
    }

    /* renamed from: i0, reason: from getter */
    public final int getMaskedSplitOutlineLayerMorphSignHandle() {
        return this.maskedSplitOutlineLayerMorphSignHandle;
    }

    /* renamed from: i1, reason: from getter */
    public final int getSplitTexHandle() {
        return this.splitTexHandle;
    }

    /* renamed from: j, reason: from getter */
    public final int getMaskedOutlineSampleMatrixHandle() {
        return this.maskedOutlineSampleMatrixHandle;
    }

    /* renamed from: j0, reason: from getter */
    public final int getMaskedSplitOutlineLayerPanHandle() {
        return this.maskedSplitOutlineLayerPanHandle;
    }

    /* renamed from: j1, reason: from getter */
    public final int getSplitThresholdHandle() {
        return this.splitThresholdHandle;
    }

    /* renamed from: k, reason: from getter */
    public final int getMaskedOutlineSlotFgMaskHandle() {
        return this.maskedOutlineSlotFgMaskHandle;
    }

    /* renamed from: k0, reason: from getter */
    public final int getMaskedSplitOutlineLayerPosHandle() {
        return this.maskedSplitOutlineLayerPosHandle;
    }

    /* renamed from: k1, reason: from getter */
    public final int getSplitUvHandle() {
        return this.splitUvHandle;
    }

    /* renamed from: l, reason: from getter */
    public final int getMaskedOutlineSlotFgMaskModeHandle() {
        return this.maskedOutlineSlotFgMaskModeHandle;
    }

    /* renamed from: l0, reason: from getter */
    public final int getMaskedSplitOutlineLayerProgram() {
        return this.maskedSplitOutlineLayerProgram;
    }

    /* renamed from: l1, reason: from getter */
    public final int getSplitVerticalHalvesHandle() {
        return this.splitVerticalHalvesHandle;
    }

    /* renamed from: m, reason: from getter */
    public final int getMaskedOutlineSlotMaskHandle() {
        return this.maskedOutlineSlotMaskHandle;
    }

    @Nullable
    /* renamed from: m0, reason: from getter */
    public final OverlayRingPreviewHandles getMaskedSplitOutlineLayerRingHandles() {
        return this.maskedSplitOutlineLayerRingHandles;
    }

    public final void m1() {
        wd8 wd8Var = wd8.a;
        il5 il5Var = il5.a;
        int iJ = wd8Var.j("\n        attribute vec2 aPosition;\n        attribute vec2 aTexCoord;\n        varying vec2 vDisplayCoord;\n        varying vec2 vScreenCoord;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vDisplayCoord = aTexCoord;\n            vScreenCoord = vec2(aPosition.x * 0.5 + 0.5, 1.0 - (aPosition.y * 0.5 + 0.5));\n        }\n    ", il5Var.i());
        this.plainProgram = iJ;
        this.plainPosHandle = GLES20.glGetAttribLocation(iJ, "aPosition");
        this.plainUvHandle = GLES20.glGetAttribLocation(this.plainProgram, "aTexCoord");
        this.plainTexHandle = GLES20.glGetUniformLocation(this.plainProgram, "uTexture");
        this.plainSampleMatrixHandle = GLES20.glGetUniformLocation(this.plainProgram, "uSampleMatrix");
        this.plainAlphaHandle = GLES20.glGetUniformLocation(this.plainProgram, "uAlpha");
        OverlayRingHandles.Companion companion = OverlayRingHandles.INSTANCE;
        this.plainRingHandles = companion.a(this.plainProgram);
        int iJ2 = wd8Var.j("\n        attribute vec2 aPosition;\n        attribute vec2 aTexCoord;\n        varying vec2 vDisplayCoord;\n        varying vec2 vScreenCoord;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vDisplayCoord = aTexCoord;\n            vScreenCoord = vec2(aPosition.x * 0.5 + 0.5, 1.0 - (aPosition.y * 0.5 + 0.5));\n        }\n    ", il5Var.m());
        this.splitProgram = iJ2;
        this.splitPosHandle = GLES20.glGetAttribLocation(iJ2, "aPosition");
        this.splitUvHandle = GLES20.glGetAttribLocation(this.splitProgram, "aTexCoord");
        this.splitTexHandle = GLES20.glGetUniformLocation(this.splitProgram, "uTexture");
        this.splitSampleMatrixHandle = GLES20.glGetUniformLocation(this.splitProgram, "uSampleMatrix");
        this.splitVerticalHalvesHandle = GLES20.glGetUniformLocation(this.splitProgram, "uVerticalSplit");
        this.splitThresholdHandle = GLES20.glGetUniformLocation(this.splitProgram, "uThreshold");
        this.splitSoftnessHandle = GLES20.glGetUniformLocation(this.splitProgram, "uSoftness");
        this.splitAlphaHandle = GLES20.glGetUniformLocation(this.splitProgram, "uAlpha");
        this.splitContentTexelHandle = GLES20.glGetUniformLocation(this.splitProgram, "uContentTexel");
        this.splitRingHandles = companion.a(this.splitProgram);
        int iJ3 = wd8Var.j("\n        attribute vec2 aPosition;\n        attribute vec2 aTexCoord;\n        varying vec2 vTexCoord;\n        varying vec2 vMaskCoord;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vTexCoord = aTexCoord;\n            vMaskCoord = vec2(\n                aPosition.x * 0.5 + 0.5,\n                1.0 - (aPosition.y * 0.5 + 0.5)\n            );\n        }\n    ", il5Var.d());
        this.maskedPlainProgram = iJ3;
        this.maskedPlainPosHandle = GLES20.glGetAttribLocation(iJ3, "aPosition");
        this.maskedPlainUvHandle = GLES20.glGetAttribLocation(this.maskedPlainProgram, "aTexCoord");
        this.maskedPlainTexHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uTexture");
        this.maskedPlainSampleMatrixHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uSampleMatrix");
        this.maskedPlainAlphaHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uAlpha");
        this.maskedPlainSlotMaskHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uSlotMask");
        this.maskedPlainSlotFgMaskHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uSlotFgMask");
        this.maskedPlainSlotMaskModeHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uSlotMaskMode");
        this.maskedPlainSlotFgMaskModeHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uSlotFgMaskMode");
        this.maskedPlainTextureWindowModeHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uTextureWindowMode");
        this.maskedPlainVisibleHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uVisible");
        this.maskedPlainPanHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uPan");
        this.maskedPlainTexMatrixHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uTexMatrix");
        this.maskedPlainRotationHandle = GLES20.glGetUniformLocation(this.maskedPlainProgram, "uRotation");
        OverlayRingPreviewHandles.Companion companion2 = OverlayRingPreviewHandles.INSTANCE;
        this.maskedPlainRingPreviewHandles = companion2.a(this.maskedPlainProgram);
        OverlayMaskOutsideHandles.Companion companion3 = OverlayMaskOutsideHandles.INSTANCE;
        this.maskedPlainMaskOutsideHandles = companion3.a(this.maskedPlainProgram);
        int iJ4 = wd8Var.j("\n        attribute vec2 aPosition;\n        attribute vec2 aTexCoord;\n        varying vec2 vTexCoord;\n        varying vec2 vMaskCoord;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vTexCoord = aTexCoord;\n            vMaskCoord = vec2(\n                aPosition.x * 0.5 + 0.5,\n                1.0 - (aPosition.y * 0.5 + 0.5)\n            );\n        }\n    ", il5Var.e());
        this.maskedSplitBgProgram = iJ4;
        this.maskedSplitBgPosHandle = GLES20.glGetAttribLocation(iJ4, "aPosition");
        this.maskedSplitBgUvHandle = GLES20.glGetAttribLocation(this.maskedSplitBgProgram, "aTexCoord");
        this.maskedSplitBgTexHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uTexture");
        this.maskedSplitBgSampleMatrixHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uSampleMatrix");
        this.maskedSplitBgVerticalHalvesHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uVerticalSplit");
        this.maskedSplitBgAlphaHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uAlpha");
        this.maskedSplitBgSlotMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uSlotMask");
        this.maskedSplitBgSlotFgMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uSlotFgMask");
        this.maskedSplitBgSlotMaskModeHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uSlotMaskMode");
        this.maskedSplitBgSlotFgMaskModeHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uSlotFgMaskMode");
        this.maskedSplitBgTextureWindowModeHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uTextureWindowMode");
        this.maskedSplitBgVisibleHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uVisible");
        this.maskedSplitBgPanHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uPan");
        this.maskedSplitBgTexMatrixHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uTexMatrix");
        this.maskedSplitBgRotationHandle = GLES20.glGetUniformLocation(this.maskedSplitBgProgram, "uRotation");
        this.maskedSplitBgRingPreviewHandles = companion2.a(this.maskedSplitBgProgram);
        this.maskedSplitBgMaskOutsideHandles = companion3.a(this.maskedSplitBgProgram);
        int iJ5 = wd8Var.j("\n        attribute vec2 aPosition;\n        attribute vec2 aTexCoord;\n        varying vec2 vTexCoord;\n        varying vec2 vMaskCoord;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vTexCoord = aTexCoord;\n            vMaskCoord = vec2(\n                aPosition.x * 0.5 + 0.5,\n                1.0 - (aPosition.y * 0.5 + 0.5)\n            );\n        }\n    ", il5Var.g());
        this.maskedSplitProgram = iJ5;
        this.maskedSplitPosHandle = GLES20.glGetAttribLocation(iJ5, "aPosition");
        this.maskedSplitUvHandle = GLES20.glGetAttribLocation(this.maskedSplitProgram, "aTexCoord");
        this.maskedSplitTexHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uTexture");
        this.maskedSplitSampleMatrixHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uSampleMatrix");
        this.maskedSplitVerticalHalvesHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uVerticalSplit");
        this.maskedSplitThresholdHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uThreshold");
        this.maskedSplitSoftnessHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uSoftness");
        this.maskedSplitAlphaHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uAlpha");
        this.maskedSplitContentTexelHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uContentTexel");
        this.maskedSplitSlotMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uSlotMask");
        this.maskedSplitSlotFgMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uSlotFgMask");
        this.maskedSplitSlotMaskModeHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uSlotMaskMode");
        this.maskedSplitSlotFgMaskModeHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uSlotFgMaskMode");
        this.maskedSplitPortraitBgSlotMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uPortraitBgSlotMask");
        this.maskedSplitTextureWindowModeHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uTextureWindowMode");
        this.maskedSplitVisibleHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uVisible");
        this.maskedSplitPanHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uPan");
        this.maskedSplitTexMatrixHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uTexMatrix");
        this.maskedSplitRotationHandle = GLES20.glGetUniformLocation(this.maskedSplitProgram, "uRotation");
        this.maskedSplitRingHandles = companion2.a(this.maskedSplitProgram);
        int iJ6 = wd8Var.j("\n        attribute vec2 aPosition;\n        attribute vec2 aTexCoord;\n        varying vec2 vTexCoord;\n        varying vec2 vMaskCoord;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vTexCoord = aTexCoord;\n            vMaskCoord = vec2(\n                aPosition.x * 0.5 + 0.5,\n                1.0 - (aPosition.y * 0.5 + 0.5)\n            );\n        }\n    ", il5Var.c());
        this.maskedOutlineProgram = iJ6;
        this.maskedOutlinePosHandle = GLES20.glGetAttribLocation(iJ6, "aPosition");
        this.maskedOutlineUvHandle = GLES20.glGetAttribLocation(this.maskedOutlineProgram, "aTexCoord");
        this.maskedOutlineTexHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uTexture");
        this.maskedOutlineSampleMatrixHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uSampleMatrix");
        this.maskedOutlineAlphaHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uAlpha");
        this.maskedOutlineSlotMaskHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uSlotMask");
        this.maskedOutlineSlotFgMaskHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uSlotFgMask");
        this.maskedOutlineSlotMaskModeHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uSlotMaskMode");
        this.maskedOutlineSlotFgMaskModeHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uSlotFgMaskMode");
        this.maskedOutlineTextureWindowModeHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uTextureWindowMode");
        this.maskedOutlineVisibleHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uVisible");
        this.maskedOutlinePanHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uPan");
        this.maskedOutlineTexMatrixHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uTexMatrix");
        this.maskedOutlineRotationHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uRotation");
        this.maskedOutlineThresholdHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uThreshold");
        this.maskedOutlineSoftnessHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uSoftness");
        this.maskedOutlineMorphRadiusHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uMorphRadiusDisplay");
        this.maskedOutlineMorphSignHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uMorphSign");
        this.maskedOutlineColorHandle = GLES20.glGetUniformLocation(this.maskedOutlineProgram, "uOutlineColor");
        this.maskedOutlineRingPreviewHandles = companion2.a(this.maskedOutlineProgram);
        this.maskedOutlineMaskOutsideHandles = companion3.a(this.maskedOutlineProgram);
        int iJ7 = wd8Var.j("\n        attribute vec2 aPosition;\n        attribute vec2 aTexCoord;\n        varying vec2 vTexCoord;\n        varying vec2 vMaskCoord;\n        void main() {\n            gl_Position = vec4(aPosition, 0.0, 1.0);\n            vTexCoord = aTexCoord;\n            vMaskCoord = vec2(\n                aPosition.x * 0.5 + 0.5,\n                1.0 - (aPosition.y * 0.5 + 0.5)\n            );\n        }\n    ", il5Var.f());
        this.maskedSplitOutlineLayerProgram = iJ7;
        this.maskedSplitOutlineLayerPosHandle = GLES20.glGetAttribLocation(iJ7, "aPosition");
        this.maskedSplitOutlineLayerUvHandle = GLES20.glGetAttribLocation(this.maskedSplitOutlineLayerProgram, "aTexCoord");
        this.maskedSplitOutlineLayerTexHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uTexture");
        this.maskedSplitOutlineLayerSampleMatrixHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uSampleMatrix");
        this.maskedSplitOutlineLayerAlphaHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uAlpha");
        this.maskedSplitOutlineLayerVerticalHalvesHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uVerticalSplit");
        this.maskedSplitOutlineLayerSlotMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uSlotMask");
        this.maskedSplitOutlineLayerSlotFgMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uSlotFgMask");
        this.maskedSplitOutlineLayerSlotMaskModeHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uSlotMaskMode");
        this.maskedSplitOutlineLayerSlotFgMaskModeHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uSlotFgMaskMode");
        this.maskedSplitOutlineLayerTextureWindowModeHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uTextureWindowMode");
        this.maskedSplitOutlineLayerVisibleHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uVisible");
        this.maskedSplitOutlineLayerPanHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uPan");
        this.maskedSplitOutlineLayerTexMatrixHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uTexMatrix");
        this.maskedSplitOutlineLayerRotationHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uRotation");
        this.maskedSplitOutlineLayerThresholdHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uThreshold");
        this.maskedSplitOutlineLayerSoftnessHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uSoftness");
        this.maskedSplitOutlineLayerMorphRadiusHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uMorphRadiusDisplay");
        this.maskedSplitOutlineLayerMorphSignHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uMorphSign");
        this.maskedSplitOutlineLayerColorHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uOutlineColor");
        this.maskedSplitOutlineLayerBgSlotMaskHandle = GLES20.glGetUniformLocation(this.maskedSplitOutlineLayerProgram, "uOutlineBgSlotMask");
        this.maskedSplitOutlineLayerRingHandles = companion2.a(this.maskedSplitOutlineLayerProgram);
    }

    /* renamed from: n, reason: from getter */
    public final int getMaskedOutlineSlotMaskModeHandle() {
        return this.maskedOutlineSlotMaskModeHandle;
    }

    /* renamed from: n0, reason: from getter */
    public final int getMaskedSplitOutlineLayerRotationHandle() {
        return this.maskedSplitOutlineLayerRotationHandle;
    }

    public final void n1() {
        int i = this.plainProgram;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.plainProgram = 0;
        }
        int i2 = this.splitProgram;
        if (i2 != 0) {
            GLES20.glDeleteProgram(i2);
            this.splitProgram = 0;
        }
        int i3 = this.maskedPlainProgram;
        if (i3 != 0) {
            GLES20.glDeleteProgram(i3);
            this.maskedPlainProgram = 0;
        }
        int i4 = this.maskedSplitBgProgram;
        if (i4 != 0) {
            GLES20.glDeleteProgram(i4);
            this.maskedSplitBgProgram = 0;
        }
        int i5 = this.maskedSplitProgram;
        if (i5 != 0) {
            GLES20.glDeleteProgram(i5);
            this.maskedSplitProgram = 0;
        }
        int i6 = this.maskedOutlineProgram;
        if (i6 != 0) {
            GLES20.glDeleteProgram(i6);
            this.maskedOutlineProgram = 0;
        }
        int i7 = this.maskedSplitOutlineLayerProgram;
        if (i7 != 0) {
            GLES20.glDeleteProgram(i7);
            this.maskedSplitOutlineLayerProgram = 0;
        }
    }

    /* renamed from: o, reason: from getter */
    public final int getMaskedOutlineTexHandle() {
        return this.maskedOutlineTexHandle;
    }

    /* renamed from: o0, reason: from getter */
    public final int getMaskedSplitOutlineLayerSampleMatrixHandle() {
        return this.maskedSplitOutlineLayerSampleMatrixHandle;
    }

    /* renamed from: p, reason: from getter */
    public final int getMaskedOutlineTexMatrixHandle() {
        return this.maskedOutlineTexMatrixHandle;
    }

    /* renamed from: p0, reason: from getter */
    public final int getMaskedSplitOutlineLayerSlotFgMaskHandle() {
        return this.maskedSplitOutlineLayerSlotFgMaskHandle;
    }

    /* renamed from: q, reason: from getter */
    public final int getMaskedOutlineTextureWindowModeHandle() {
        return this.maskedOutlineTextureWindowModeHandle;
    }

    /* renamed from: q0, reason: from getter */
    public final int getMaskedSplitOutlineLayerSlotFgMaskModeHandle() {
        return this.maskedSplitOutlineLayerSlotFgMaskModeHandle;
    }

    /* renamed from: r, reason: from getter */
    public final int getMaskedOutlineUvHandle() {
        return this.maskedOutlineUvHandle;
    }

    /* renamed from: r0, reason: from getter */
    public final int getMaskedSplitOutlineLayerSlotMaskHandle() {
        return this.maskedSplitOutlineLayerSlotMaskHandle;
    }

    /* renamed from: s, reason: from getter */
    public final int getMaskedOutlineVisibleHandle() {
        return this.maskedOutlineVisibleHandle;
    }

    /* renamed from: s0, reason: from getter */
    public final int getMaskedSplitOutlineLayerSlotMaskModeHandle() {
        return this.maskedSplitOutlineLayerSlotMaskModeHandle;
    }

    /* renamed from: t, reason: from getter */
    public final int getMaskedPlainAlphaHandle() {
        return this.maskedPlainAlphaHandle;
    }

    /* renamed from: t0, reason: from getter */
    public final int getMaskedSplitOutlineLayerSoftnessHandle() {
        return this.maskedSplitOutlineLayerSoftnessHandle;
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final OverlayMaskOutsideHandles getMaskedPlainMaskOutsideHandles() {
        return this.maskedPlainMaskOutsideHandles;
    }

    /* renamed from: u0, reason: from getter */
    public final int getMaskedSplitOutlineLayerTexHandle() {
        return this.maskedSplitOutlineLayerTexHandle;
    }

    /* renamed from: v, reason: from getter */
    public final int getMaskedPlainPanHandle() {
        return this.maskedPlainPanHandle;
    }

    /* renamed from: v0, reason: from getter */
    public final int getMaskedSplitOutlineLayerTexMatrixHandle() {
        return this.maskedSplitOutlineLayerTexMatrixHandle;
    }

    /* renamed from: w, reason: from getter */
    public final int getMaskedPlainPosHandle() {
        return this.maskedPlainPosHandle;
    }

    /* renamed from: w0, reason: from getter */
    public final int getMaskedSplitOutlineLayerTextureWindowModeHandle() {
        return this.maskedSplitOutlineLayerTextureWindowModeHandle;
    }

    /* renamed from: x, reason: from getter */
    public final int getMaskedPlainProgram() {
        return this.maskedPlainProgram;
    }

    /* renamed from: x0, reason: from getter */
    public final int getMaskedSplitOutlineLayerThresholdHandle() {
        return this.maskedSplitOutlineLayerThresholdHandle;
    }

    @Nullable
    /* renamed from: y, reason: from getter */
    public final OverlayRingPreviewHandles getMaskedPlainRingPreviewHandles() {
        return this.maskedPlainRingPreviewHandles;
    }

    /* renamed from: y0, reason: from getter */
    public final int getMaskedSplitOutlineLayerUvHandle() {
        return this.maskedSplitOutlineLayerUvHandle;
    }

    /* renamed from: z, reason: from getter */
    public final int getMaskedPlainRotationHandle() {
        return this.maskedPlainRotationHandle;
    }

    /* renamed from: z0, reason: from getter */
    public final int getMaskedSplitOutlineLayerVerticalHalvesHandle() {
        return this.maskedSplitOutlineLayerVerticalHalvesHandle;
    }
}
