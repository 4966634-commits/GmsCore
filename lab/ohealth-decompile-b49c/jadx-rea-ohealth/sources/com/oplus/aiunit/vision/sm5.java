package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0003\b\u0095\u0001\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\"\u0010\"\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\"\u0010&\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\"\u0010*\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0015\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\"\u0010.\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0015\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R\"\u00102\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0015\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\"\u00106\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0015\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019R\"\u0010:\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0015\u001a\u0004\b8\u0010\u0017\"\u0004\b9\u0010\u0019R\"\u0010>\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0015\u001a\u0004\b<\u0010\u0017\"\u0004\b=\u0010\u0019R\"\u0010A\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017\"\u0004\b@\u0010\u0019R\"\u0010E\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0015\u001a\u0004\bC\u0010\u0017\"\u0004\bD\u0010\u0019R$\u0010M\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010Y\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010H\u001a\u0004\bW\u0010J\"\u0004\bX\u0010LR$\u0010]\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010R\"\u0004\b\\\u0010TR\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010h\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010\u0015\u001a\u0004\b+\u0010\u0017\"\u0004\bg\u0010\u0019R\"\u0010k\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010\u0015\u001a\u0004\b'\u0010\u0017\"\u0004\bj\u0010\u0019R\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010z\u001a\u0004\u0018\u00010t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\"\u0010|\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b;\u0010\u0017\"\u0004\b{\u0010\u0019R\"\u0010\u007f\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010\u0015\u001a\u0004\b7\u0010\u0017\"\u0004\b~\u0010\u0019R)\u0010\u0086\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\b\u0005\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R)\u0010\u0089\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0087\u0001\u0010\u0082\u0001\u001a\u0005\b\u000b\u0010\u0083\u0001\"\u0006\b\u0088\u0001\u0010\u0085\u0001R(\u0010\u008b\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u0082\u0001\u001a\u0005\b\u0015\u0010\u0083\u0001\"\u0006\b\u008a\u0001\u0010\u0085\u0001R*\u0010\u008f\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u0082\u0001\u001a\u0006\b\u008d\u0001\u0010\u0083\u0001\"\u0006\b\u008e\u0001\u0010\u0085\u0001R*\u0010\u0093\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0082\u0001\u001a\u0006\b\u0091\u0001\u0010\u0083\u0001\"\u0006\b\u0092\u0001\u0010\u0085\u0001R*\u0010\u0096\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0082\u0001\u001a\u0006\b\u0094\u0001\u0010\u0083\u0001\"\u0006\b\u0095\u0001\u0010\u0085\u0001R*\u0010\u009a\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0082\u0001\u001a\u0006\b\u0098\u0001\u0010\u0083\u0001\"\u0006\b\u0099\u0001\u0010\u0085\u0001R*\u0010\u009d\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u0082\u0001\u001a\u0006\b\u009b\u0001\u0010\u0083\u0001\"\u0006\b\u009c\u0001\u0010\u0085\u0001R)\u0010\u009f\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0015\u0010\u0082\u0001\u001a\u0006\b\u0081\u0001\u0010\u0083\u0001\"\u0006\b\u009e\u0001\u0010\u0085\u0001R*\u0010£\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010\u0082\u0001\u001a\u0006\b¡\u0001\u0010\u0083\u0001\"\u0006\b¢\u0001\u0010\u0085\u0001R)\u0010¦\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¤\u0001\u0010\u0082\u0001\u001a\u0005\b/\u0010\u0083\u0001\"\u0006\b¥\u0001\u0010\u0085\u0001R*\u0010ª\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010\u0082\u0001\u001a\u0006\b¨\u0001\u0010\u0083\u0001\"\u0006\b©\u0001\u0010\u0085\u0001R*\u0010®\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010\u0082\u0001\u001a\u0006\b¬\u0001\u0010\u0083\u0001\"\u0006\b\u00ad\u0001\u0010\u0085\u0001R*\u0010²\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010\u0082\u0001\u001a\u0006\b°\u0001\u0010\u0083\u0001\"\u0006\b±\u0001\u0010\u0085\u0001R*\u0010¶\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010\u0082\u0001\u001a\u0006\b´\u0001\u0010\u0083\u0001\"\u0006\bµ\u0001\u0010\u0085\u0001R&\u0010º\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b·\u0001\u0010`\u001a\u0005\b¸\u0001\u0010b\"\u0005\b¹\u0001\u0010dR%\u0010½\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b(\u0010`\u001a\u0005\b»\u0001\u0010b\"\u0005\b¼\u0001\u0010dR&\u0010À\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010\u0015\u001a\u0005\b¾\u0001\u0010\u0017\"\u0005\b¿\u0001\u0010\u0019R&\u0010Ã\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010\u0015\u001a\u0005\bÁ\u0001\u0010\u0017\"\u0005\bÂ\u0001\u0010\u0019R&\u0010Æ\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010`\u001a\u0005\bÄ\u0001\u0010b\"\u0005\bÅ\u0001\u0010dR&\u0010Ê\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÇ\u0001\u0010`\u001a\u0005\bÈ\u0001\u0010b\"\u0005\bÉ\u0001\u0010dR&\u0010Í\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bË\u0001\u0010`\u001a\u0005\b·\u0001\u0010b\"\u0005\bÌ\u0001\u0010dR&\u0010Ñ\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÎ\u0001\u0010`\u001a\u0005\bÏ\u0001\u0010b\"\u0005\bÐ\u0001\u0010dR%\u0010Ô\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÒ\u0001\u0010`\u001a\u0004\b\u001f\u0010b\"\u0005\bÓ\u0001\u0010dR%\u0010×\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÕ\u0001\u0010`\u001a\u0004\b#\u0010b\"\u0005\bÖ\u0001\u0010dR%\u0010Ú\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b`\u0010\u0015\u001a\u0005\bØ\u0001\u0010\u0017\"\u0005\bÙ\u0001\u0010\u0019R&\u0010Þ\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÛ\u0001\u0010\u0015\u001a\u0005\bÜ\u0001\u0010\u0017\"\u0005\bÝ\u0001\u0010\u0019R&\u0010â\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bß\u0001\u0010\u0015\u001a\u0005\bà\u0001\u0010\u0017\"\u0005\bá\u0001\u0010\u0019R&\u0010å\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bã\u0001\u0010`\u001a\u0005\b\u0087\u0001\u0010b\"\u0005\bä\u0001\u0010dR$\u0010ç\u0001\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bC\u0010`\u001a\u0004\b3\u0010b\"\u0005\bæ\u0001\u0010dR&\u0010ê\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010\u0015\u001a\u0005\bè\u0001\u0010\u0017\"\u0005\bé\u0001\u0010\u0019R&\u0010í\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010\u0015\u001a\u0005\bë\u0001\u0010\u0017\"\u0005\bì\u0001\u0010\u0019R&\u0010ð\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bë\u0001\u0010\u0015\u001a\u0005\bî\u0001\u0010\u0017\"\u0005\bï\u0001\u0010\u0019R&\u0010ò\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bè\u0001\u0010\u0015\u001a\u0005\b§\u0001\u0010\u0017\"\u0005\bñ\u0001\u0010\u0019R&\u0010ô\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bî\u0001\u0010\u0015\u001a\u0005\b¤\u0001\u0010\u0017\"\u0005\bó\u0001\u0010\u0019R&\u0010ö\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010\u0015\u001a\u0005\b«\u0001\u0010\u0017\"\u0005\bõ\u0001\u0010\u0019R%\u0010ø\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u009b\u0001\u0010\u0015\u001a\u0004\bV\u0010\u0017\"\u0005\b÷\u0001\u0010\u0019R$\u0010ú\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bo\u0010\u0015\u001a\u0004\bf\u0010\u0017\"\u0005\bù\u0001\u0010\u0019R%\u0010ü\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÏ\u0001\u0010\u0015\u001a\u0004\bZ\u0010\u0017\"\u0005\bû\u0001\u0010\u0019R%\u0010þ\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÈ\u0001\u0010\u0015\u001a\u0004\bG\u0010\u0017\"\u0005\bý\u0001\u0010\u0019R%\u0010\u0080\u0002\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÄ\u0001\u0010\u0015\u001a\u0004\bO\u0010\u0017\"\u0005\bÿ\u0001\u0010\u0019R$\u0010\u0082\u0002\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bv\u0010\u0015\u001a\u0004\b_\u0010\u0017\"\u0005\b\u0081\u0002\u0010\u0019R*\u0010\u0086\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0002\u0010\u0082\u0001\u001a\u0006\b\u0084\u0002\u0010\u0083\u0001\"\u0006\b\u0085\u0002\u0010\u0085\u0001R*\u0010\u008a\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0002\u0010\u0082\u0001\u001a\u0006\b\u0088\u0002\u0010\u0083\u0001\"\u0006\b\u0089\u0002\u0010\u0085\u0001R*\u0010\u008c\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0002\u0010\u0082\u0001\u001a\u0006\b \u0001\u0010\u0083\u0001\"\u0006\b\u008b\u0002\u0010\u0085\u0001R)\u0010\u008f\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b$\u0010\u0082\u0001\u001a\u0006\b\u008d\u0002\u0010\u0083\u0001\"\u0006\b\u008e\u0002\u0010\u0085\u0001R\u0019\u0010\u0090\u0002\u001a\u00020\n8\u0006¢\u0006\r\n\u0004\ba\u0010\f\u001a\u0005\b\u0090\u0001\u0010\u000eR)\u0010\u0092\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b[\u0010\u0082\u0001\u001a\u0006\b\u0097\u0001\u0010\u0083\u0001\"\u0006\b\u0091\u0002\u0010\u0085\u0001R%\u0010\u0094\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bW\u0010`\u001a\u0005\b\u0082\u0001\u0010b\"\u0005\b\u0093\u0002\u0010dR\u0018\u0010\u0095\u0002\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b?\u0010\u000eR,\u0010\u009c\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0002\u0010\u0098\u0002\u001a\u0006\bã\u0001\u0010\u0099\u0002\"\u0006\b\u009a\u0002\u0010\u009b\u0002R,\u0010\u009f\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009d\u0002\u0010\u0098\u0002\u001a\u0006\bË\u0001\u0010\u0099\u0002\"\u0006\b\u009e\u0002\u0010\u009b\u0002R,\u0010¢\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0002\u0010\u0098\u0002\u001a\u0006\bÇ\u0001\u0010\u0099\u0002\"\u0006\b¡\u0002\u0010\u009b\u0002R+\u0010¤\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b0\u0010\u0098\u0002\u001a\u0006\bß\u0001\u0010\u0099\u0002\"\u0006\b£\u0002\u0010\u009b\u0002R,\u0010§\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0002\u0010\u0098\u0002\u001a\u0006\bÕ\u0001\u0010\u0099\u0002\"\u0006\b¦\u0002\u0010\u009b\u0002R+\u0010ª\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¨\u0002\u0010\u0098\u0002\u001a\u0005\b`\u0010\u0099\u0002\"\u0006\b©\u0002\u0010\u009b\u0002R+\u0010¬\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b8\u0010\u0098\u0002\u001a\u0006\bÛ\u0001\u0010\u0099\u0002\"\u0006\b«\u0002\u0010\u009b\u0002R,\u0010¯\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0002\u0010\u0098\u0002\u001a\u0006\bÒ\u0001\u0010\u0099\u0002\"\u0006\b®\u0002\u0010\u009b\u0002R+\u0010±\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b4\u0010\u0098\u0002\u001a\u0006\bÎ\u0001\u0010\u0099\u0002\"\u0006\b°\u0002\u0010\u009b\u0002R)\u0010¸\u0002\u001a\u00030²\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bQ\u0010³\u0002\u001a\u0006\b´\u0002\u0010µ\u0002\"\u0006\b¶\u0002\u0010·\u0002R)\u0010º\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bI\u0010\u0082\u0001\u001a\u0006\b\u0083\u0002\u0010\u0083\u0001\"\u0006\b¹\u0002\u0010\u0085\u0001R)\u0010¼\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\r\u0010\u0082\u0001\u001a\u0006\b\u0087\u0002\u0010\u0083\u0001\"\u0006\b»\u0002\u0010\u0085\u0001R,\u0010Â\u0002\u001a\u0005\u0018\u00010½\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0002\u0010¾\u0002\u001a\u0006\b\u008c\u0001\u0010¿\u0002\"\u0006\bÀ\u0002\u0010Á\u0002R*\u0010Ä\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b,\u0010\u0098\u0002\u001a\u0005\b\u0010\u0010\u0099\u0002\"\u0006\bÃ\u0002\u0010\u009b\u0002R&\u0010Ç\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0002\u0010`\u001a\u0005\bÅ\u0002\u0010b\"\u0005\bÆ\u0002\u0010dR$\u0010É\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b \u0010`\u001a\u0004\bB\u0010b\"\u0005\bÈ\u0002\u0010dR%\u0010Ì\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÊ\u0002\u0010`\u001a\u0004\bi\u0010b\"\u0005\bË\u0002\u0010dR&\u0010Ï\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÍ\u0002\u0010`\u001a\u0005\b¯\u0001\u0010b\"\u0005\bÎ\u0002\u0010dR*\u0010Õ\u0002\u001a\u00030Ð\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0002\u0010Ñ\u0002\u001a\u0006\b³\u0001\u0010Ò\u0002\"\u0006\bÓ\u0002\u0010Ô\u0002R&\u0010Ø\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010`\u001a\u0005\bÖ\u0002\u0010b\"\u0005\b×\u0002\u0010dR%\u0010Ú\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bà\u0001\u0010`\u001a\u0004\b}\u0010b\"\u0005\bÙ\u0002\u0010dR&\u0010Ü\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÜ\u0001\u0010`\u001a\u0005\bÊ\u0002\u0010b\"\u0005\bÛ\u0002\u0010dR&\u0010Þ\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010`\u001a\u0005\bÍ\u0002\u0010b\"\u0005\bÝ\u0002\u0010dR%\u0010à\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0016\u0010`\u001a\u0005\b \u0002\u0010b\"\u0005\bß\u0002\u0010dR*\u0010â\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010\u0082\u0001\u001a\u0006\b\u0097\u0002\u0010\u0083\u0001\"\u0006\bá\u0002\u0010\u0085\u0001R*\u0010ä\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010\u0082\u0001\u001a\u0006\b¥\u0002\u0010\u0083\u0001\"\u0006\bã\u0002\u0010\u0085\u0001R*\u0010æ\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¾\u0001\u0010\u0082\u0001\u001a\u0006\b\u00ad\u0002\u0010\u0083\u0001\"\u0006\bå\u0002\u0010\u0085\u0001R*\u0010è\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u0082\u0001\u001a\u0006\b\u009d\u0002\u0010\u0083\u0001\"\u0006\bç\u0002\u0010\u0085\u0001R*\u0010ê\u0002\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010\u0082\u0001\u001a\u0006\b¨\u0002\u0010\u0083\u0001\"\u0006\bé\u0002\u0010\u0085\u0001R)\u0010ð\u0002\u001a\u00030ë\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b´\u0002\u0010ì\u0002\u001a\u0005\b\u001b\u0010í\u0002\"\u0006\bî\u0002\u0010ï\u0002R%\u0010ò\u0002\u001a\u00020^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÖ\u0002\u0010`\u001a\u0004\bm\u0010b\"\u0005\bñ\u0002\u0010d¨\u0006ó\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/sm5;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicBoolean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/atomic/AtomicBoolean;", "y", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "frameAvailable", "", "b", "[F", "J0", "()[F", "texMatrix", "c", "C", "identityTexMatrix", "", "d", "I", "V0", "()I", "M2", "(I)V", "videoTextureId", "e", "x0", "p2", "standbyVideoTextureId", "f", "N0", "E2", "underVideoOverlayTextureId", "g", "t0", "l2", "slotBackOverlayTextureId", CmcdData.STREAMING_FORMAT_HLS, "Q", "O1", "overlayTextureId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "L0", "C2", "topOverlayTextureId", "j", "B0", "t2", "staticBgTextureId", "k", "G0", "y2", "staticPlateTextureId", CmcdData.STREAM_TYPE_LIVE, "E0", "w2", "staticFgTextureId", CmcdData.OBJECT_TYPE_MANIFEST, "x", "z1", "fgMaskTextureId", "n", "g1", "bgMaskTextureId", "o", "d0", "b2", "placeholderMaskTextureId", "Landroid/graphics/SurfaceTexture;", TtmlNode.TAG_P, "Landroid/graphics/SurfaceTexture;", "I0", "()Landroid/graphics/SurfaceTexture;", "A2", "(Landroid/graphics/SurfaceTexture;)V", "surfaceTexture", "Landroid/view/Surface;", "q", "Landroid/view/Surface;", "H0", "()Landroid/view/Surface;", "z2", "(Landroid/view/Surface;)V", "surface", "r", "w0", "o2", "standbySurfaceTexture", CmcdData.STREAMING_FORMAT_SS, "v0", "n2", "standbySurface", "", "t", "Z", "u0", "()Z", "m2", "(Z)V", "standbyFrameAvailable", "u", "l1", "composeFboTexId", "v", "k1", "composeFboId", "Lcom/oplus/aiunit/vision/hpe;", "w", "Lcom/oplus/aiunit/vision/hpe;", "l0", "()Lcom/oplus/aiunit/vision/hpe;", "f2", "(Lcom/oplus/aiunit/vision/hpe;)V", "presentationShapeSpec", "Lcom/oplus/aiunit/vision/p4h;", "Lcom/oplus/aiunit/vision/p4h;", "p0", "()Lcom/oplus/aiunit/vision/p4h;", "j2", "(Lcom/oplus/aiunit/vision/p4h;)V", "ringPreviewParams", "p1", "contentWidthPx", "z", "o1", "contentHeightPx", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, UserInfo.SEX_FEMALE, "()F", "d1", "(F)V", "bRingOffsetLeftPx", "B", "e1", "bRingOffsetTopPx", "setMaskThreshold", "maskThreshold", "D", "H", "setMaskSoftness", "maskSoftness", ExifInterface.LONGITUDE_EAST, "e0", "setPortraitCenterX", "portraitCenterX", "f0", "setPortraitCenterY", "portraitCenterY", "G", "j0", "setPortraitScaleX", "portraitScaleX", "k0", "setPortraitScaleY", "portraitScaleY", "C1", "globalZoom", "J", "W0", "N2", "viewAspect", "K", "m1", "contentAspect", "L", "a1", "R2", "visibleWidth", "M", "Z0", "Q2", "visibleHeight", "N", "R", "P1", "panX", UserInfo.SEX_OTHER, "S", "Q1", "panY", "P", ExifInterface.GPS_DIRECTION_TRUE, Node.I_TAG, "pendingDefaultCenterPan", "R0", "I2", "userTextureWindowLocked", "Y0", "P2", "viewWidthPx", "X0", "O2", "viewHeightPx", "o0", "i2", "requireRingBeforePresent", "U", "n0", "h2", "requireOverlayBeforePresent", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "N1", "overlayPresentReady", ExifInterface.LONGITUDE_WEST, "m0", "g2", "requireColdStartCompositeBeforePresent", "X", "i1", "coldStartCompositeReady", "Y", "j1", "coldStartDeferStaticOverlays", "U0", "L2", "videoRotationDegrees", "a0", "T0", "K2", "videoBufferWidth", "b0", "S0", "J2", "videoBufferHeight", "c0", "D1", "hasPresentedStageFrame", "n1", "contentDirty", "h0", "d2", "portraitFrameWidth", "g0", "c2", "portraitFrameHeight", "i0", "e2", "portraitRotationDegrees", "J1", "originalFrameWidth", "I1", "originalFrameHeight", "K1", "originalRotationDegrees", "t1", "debugFrameCount", "w1", "debugSkipBgLogCount", "u1", "debugHybridDepthDrawLogCount", "r1", "debugExportCaptureOutlineLogCount", "s1", "debugExportFboClearLogCount", "v1", "debugRingBindLogCount", "q0", "M0", "D2", "underVideoOverlayAlpha", "r0", "s0", "k2", "slotBackOverlayAlpha", "H1", "middleAlpha", "K0", "B2", "topOverlayAlpha", "maskOutsideColorRgb", "G1", "maskOutsideVideoAlpha", "F1", "maskOutsidePreviewEnabled", "cutoutColorRgb", "Landroid/graphics/Bitmap;", "y0", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "a2", "(Landroid/graphics/Bitmap;)V", "pendingUnderVideoBitmap", "z0", "T1", "pendingSlotBackBitmap", "A0", "S1", "pendingMiddleBitmap", "Z1", "pendingTopBitmap", "C0", "W1", "pendingStaticBgBitmap", "D0", "X1", "pendingStaticFgBitmap", "Y1", "pendingStaticPlateBitmap", "F0", "V1", "pendingSlotFgMaskBitmap", "U1", "pendingSlotBgMaskBitmap", "Lcom/oplus/aiunit/vision/rxe;", "Lcom/oplus/aiunit/vision/rxe;", "b1", "()Lcom/oplus/aiunit/vision/rxe;", "S2", "(Lcom/oplus/aiunit/vision/rxe;)V", "windowPolicy", "setScalePivotU", "scalePivotU", "setScalePivotV", "scalePivotV", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "E1", "(Landroid/graphics/RectF;)V", "maskLimitRectNorm", "f1", "bgMaskBitmapForLimitRect", "Q0", "H2", "userMaskEffectEnabled", "q1", "cutoutEnabled", "O0", "x1", "depthEffectEnabled", "P0", "L1", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", "M1", "(Lcom/oplus/aiunit/vision/dxd;)V", "outlineParams", "c1", "B1", "isFusedStage", "A1", "fusedLeftHalfBgMode", "F2", "useSplitVideoSampling", "G2", "useStaticBgFgImages", "s2", "staticBgPortraitVideoMode", "q2", "staticBgAlpha", "u2", "staticFgAlpha", "x2", "staticPlateAlpha", "r2", "staticBgContentAspect", "v2", "staticFgContentAspect", "", "Ljava/lang/String;", "()Ljava/lang/String;", "h1", "(Ljava/lang/String;)V", "borderPlateDrawLogKey", "y1", "exportFboCaptureActive", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class sm5 {

    /* renamed from: A, reason: from kotlin metadata */
    public float bRingOffsetLeftPx;

    /* renamed from: A0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingMiddleBitmap;

    /* renamed from: B, reason: from kotlin metadata */
    public float bRingOffsetTopPx;

    /* renamed from: B0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingTopBitmap;

    /* renamed from: C0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingStaticBgBitmap;

    /* renamed from: D0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingStaticFgBitmap;

    /* renamed from: E, reason: from kotlin metadata */
    public float portraitCenterX;

    /* renamed from: E0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingStaticPlateBitmap;

    /* renamed from: F, reason: from kotlin metadata */
    public float portraitCenterY;

    /* renamed from: F0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingSlotFgMaskBitmap;

    /* renamed from: G0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingSlotBgMaskBitmap;

    /* renamed from: K0, reason: from kotlin metadata */
    @Nullable
    public RectF maskLimitRectNorm;

    /* renamed from: L0, reason: from kotlin metadata */
    @Nullable
    public Bitmap bgMaskBitmapForLimitRect;

    /* renamed from: N, reason: from kotlin metadata */
    public float panX;

    /* renamed from: N0, reason: from kotlin metadata */
    public boolean cutoutEnabled;

    /* renamed from: O, reason: from kotlin metadata */
    public float panY;

    /* renamed from: O0, reason: from kotlin metadata */
    public boolean depthEffectEnabled;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean pendingDefaultCenterPan;

    /* renamed from: P0, reason: from kotlin metadata */
    public boolean outlineEffectEnabled;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean userTextureWindowLocked;

    /* renamed from: R0, reason: from kotlin metadata */
    public boolean isFusedStage;

    /* renamed from: S0, reason: from kotlin metadata */
    public boolean fusedLeftHalfBgMode;

    /* renamed from: T, reason: from kotlin metadata */
    public boolean requireRingBeforePresent;

    /* renamed from: T0, reason: from kotlin metadata */
    public boolean useSplitVideoSampling;

    /* renamed from: U, reason: from kotlin metadata */
    public boolean requireOverlayBeforePresent;

    /* renamed from: U0, reason: from kotlin metadata */
    public boolean useStaticBgFgImages;

    /* renamed from: V0, reason: from kotlin metadata */
    public boolean staticBgPortraitVideoMode;

    /* renamed from: W, reason: from kotlin metadata */
    public boolean requireColdStartCompositeBeforePresent;

    /* renamed from: Z, reason: from kotlin metadata */
    public int videoRotationDegrees;

    /* renamed from: a0, reason: from kotlin metadata */
    public int videoBufferWidth;

    /* renamed from: b0, reason: from kotlin metadata */
    public int videoBufferHeight;

    /* renamed from: c0, reason: from kotlin metadata */
    public boolean hasPresentedStageFrame;

    /* renamed from: c1, reason: from kotlin metadata */
    public boolean exportFboCaptureActive;

    /* renamed from: d, reason: from kotlin metadata */
    public int videoTextureId;

    /* renamed from: e, reason: from kotlin metadata */
    public int standbyVideoTextureId;

    /* renamed from: e0, reason: from kotlin metadata */
    public int portraitFrameWidth;

    /* renamed from: f, reason: from kotlin metadata */
    public int underVideoOverlayTextureId;

    /* renamed from: f0, reason: from kotlin metadata */
    public int portraitFrameHeight;

    /* renamed from: g, reason: from kotlin metadata */
    public int slotBackOverlayTextureId;

    /* renamed from: g0, reason: from kotlin metadata */
    public int portraitRotationDegrees;

    /* renamed from: h, reason: from kotlin metadata */
    public int overlayTextureId;

    /* renamed from: h0, reason: from kotlin metadata */
    public int originalFrameWidth;

    /* renamed from: i, reason: from kotlin metadata */
    public int topOverlayTextureId;

    /* renamed from: i0, reason: from kotlin metadata */
    public int originalFrameHeight;

    /* renamed from: j, reason: from kotlin metadata */
    public int staticBgTextureId;

    /* renamed from: j0, reason: from kotlin metadata */
    public int originalRotationDegrees;

    /* renamed from: k, reason: from kotlin metadata */
    public int staticPlateTextureId;

    /* renamed from: k0, reason: from kotlin metadata */
    public int debugFrameCount;

    /* renamed from: l, reason: from kotlin metadata */
    public int staticFgTextureId;

    /* renamed from: l0, reason: from kotlin metadata */
    public int debugSkipBgLogCount;

    /* renamed from: m, reason: from kotlin metadata */
    public int fgMaskTextureId;

    /* renamed from: m0, reason: from kotlin metadata */
    public int debugHybridDepthDrawLogCount;

    /* renamed from: n, reason: from kotlin metadata */
    public int bgMaskTextureId;

    /* renamed from: n0, reason: from kotlin metadata */
    public int debugExportCaptureOutlineLogCount;

    /* renamed from: o, reason: from kotlin metadata */
    public int placeholderMaskTextureId;

    /* renamed from: o0, reason: from kotlin metadata */
    public int debugExportFboClearLogCount;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public SurfaceTexture surfaceTexture;

    /* renamed from: p0, reason: from kotlin metadata */
    public int debugRingBindLogCount;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Surface surface;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public SurfaceTexture standbySurfaceTexture;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Surface standbySurface;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean standbyFrameAvailable;

    /* renamed from: u, reason: from kotlin metadata */
    public int composeFboTexId;

    /* renamed from: v, reason: from kotlin metadata */
    public int composeFboId;

    /* renamed from: w0, reason: from kotlin metadata */
    public boolean maskOutsidePreviewEnabled;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public RingPreviewParams ringPreviewParams;

    /* renamed from: y0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingUnderVideoBitmap;

    /* renamed from: z0, reason: from kotlin metadata */
    @Nullable
    public Bitmap pendingSlotBackBitmap;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean frameAvailable = new AtomicBoolean(false);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final float[] texMatrix = new float[16];

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final float[] identityTexMatrix = new float[16];

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public PlayerPresentationShapeSpec presentationShapeSpec = new PlayerPresentationShapeSpec(null, 0.0f, 3, null);

    /* renamed from: y, reason: from kotlin metadata */
    public int contentWidthPx = 1;

    /* renamed from: z, reason: from kotlin metadata */
    public int contentHeightPx = 1;

    /* renamed from: C, reason: from kotlin metadata */
    public float maskThreshold = 0.5f;

    /* renamed from: D, reason: from kotlin metadata */
    public float maskSoftness = 0.08f;

    /* renamed from: G, reason: from kotlin metadata */
    public float portraitScaleX = 1.0f;

    /* renamed from: H, reason: from kotlin metadata */
    public float portraitScaleY = 1.0f;

    /* renamed from: I, reason: from kotlin metadata */
    public float globalZoom = 1.0f;

    /* renamed from: J, reason: from kotlin metadata */
    public float viewAspect = 1.0f;

    /* renamed from: K, reason: from kotlin metadata */
    public float contentAspect = 1.7777778f;

    /* renamed from: L, reason: from kotlin metadata */
    public float visibleWidth = 1.0f;

    /* renamed from: M, reason: from kotlin metadata */
    public float visibleHeight = 1.0f;

    /* renamed from: R, reason: from kotlin metadata */
    public int viewWidthPx = 1;

    /* renamed from: S, reason: from kotlin metadata */
    public int viewHeightPx = 1;

    /* renamed from: V, reason: from kotlin metadata */
    public boolean overlayPresentReady = true;

    /* renamed from: X, reason: from kotlin metadata */
    public boolean coldStartCompositeReady = true;

    /* renamed from: Y, reason: from kotlin metadata */
    public boolean coldStartDeferStaticOverlays = true;

    /* renamed from: d0, reason: from kotlin metadata */
    public volatile boolean contentDirty = true;

    /* renamed from: q0, reason: from kotlin metadata */
    public float underVideoOverlayAlpha = 1.0f;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public float slotBackOverlayAlpha = 1.0f;

    /* renamed from: s0, reason: from kotlin metadata */
    public float middleAlpha = 1.0f;

    /* renamed from: t0, reason: from kotlin metadata */
    public float topOverlayAlpha = 1.0f;

    /* renamed from: u0, reason: from kotlin metadata */
    @NotNull
    public final float[] maskOutsideColorRgb = {0.5f, 0.5f, 0.5f};

    /* renamed from: v0, reason: from kotlin metadata */
    public float maskOutsideVideoAlpha = 0.25f;

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public final float[] cutoutColorRgb = {0.0f, 1.0f, 0.0f};

    /* renamed from: H0, reason: from kotlin metadata */
    @NotNull
    public PreviewWindowPolicy windowPolicy = PreviewWindowPolicy.INSTANCE.b();

    /* renamed from: I0, reason: from kotlin metadata */
    public float scalePivotU = 0.5f;

    /* renamed from: J0, reason: from kotlin metadata */
    public float scalePivotV = 0.5f;

    /* renamed from: M0, reason: from kotlin metadata */
    public boolean userMaskEffectEnabled = true;

    /* renamed from: Q0, reason: from kotlin metadata */
    @NotNull
    public OutlineMaskParams outlineParams = new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null);

    /* renamed from: W0, reason: from kotlin metadata */
    public float staticBgAlpha = 1.0f;

    /* renamed from: X0, reason: from kotlin metadata */
    public float staticFgAlpha = 1.0f;

    /* renamed from: Y0, reason: from kotlin metadata */
    public float staticPlateAlpha = 1.0f;

    /* renamed from: Z0, reason: from kotlin metadata */
    public float staticBgContentAspect = 1.0f;

    /* renamed from: a1, reason: from kotlin metadata */
    public float staticFgContentAspect = 1.0f;

    /* renamed from: b1, reason: from kotlin metadata */
    @NotNull
    public String borderPlateDrawLogKey = "";

    /* renamed from: A, reason: from getter */
    public final float getGlobalZoom() {
        return this.globalZoom;
    }

    /* renamed from: A0, reason: from getter */
    public final boolean getStaticBgPortraitVideoMode() {
        return this.staticBgPortraitVideoMode;
    }

    public final void A1(boolean z) {
        this.fusedLeftHalfBgMode = z;
    }

    public final void A2(@Nullable SurfaceTexture surfaceTexture) {
        this.surfaceTexture = surfaceTexture;
    }

    /* renamed from: B, reason: from getter */
    public final boolean getHasPresentedStageFrame() {
        return this.hasPresentedStageFrame;
    }

    /* renamed from: B0, reason: from getter */
    public final int getStaticBgTextureId() {
        return this.staticBgTextureId;
    }

    public final void B1(boolean z) {
        this.isFusedStage = z;
    }

    public final void B2(float f) {
        this.topOverlayAlpha = f;
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final float[] getIdentityTexMatrix() {
        return this.identityTexMatrix;
    }

    /* renamed from: C0, reason: from getter */
    public final float getStaticFgAlpha() {
        return this.staticFgAlpha;
    }

    public final void C1(float f) {
        this.globalZoom = f;
    }

    public final void C2(int i) {
        this.topOverlayTextureId = i;
    }

    @Nullable
    /* renamed from: D, reason: from getter */
    public final RectF getMaskLimitRectNorm() {
        return this.maskLimitRectNorm;
    }

    /* renamed from: D0, reason: from getter */
    public final float getStaticFgContentAspect() {
        return this.staticFgContentAspect;
    }

    public final void D1(boolean z) {
        this.hasPresentedStageFrame = z;
    }

    public final void D2(float f) {
        this.underVideoOverlayAlpha = f;
    }

    @NotNull
    /* renamed from: E, reason: from getter */
    public final float[] getMaskOutsideColorRgb() {
        return this.maskOutsideColorRgb;
    }

    /* renamed from: E0, reason: from getter */
    public final int getStaticFgTextureId() {
        return this.staticFgTextureId;
    }

    public final void E1(@Nullable RectF rectF) {
        this.maskLimitRectNorm = rectF;
    }

    public final void E2(int i) {
        this.underVideoOverlayTextureId = i;
    }

    /* renamed from: F, reason: from getter */
    public final boolean getMaskOutsidePreviewEnabled() {
        return this.maskOutsidePreviewEnabled;
    }

    /* renamed from: F0, reason: from getter */
    public final float getStaticPlateAlpha() {
        return this.staticPlateAlpha;
    }

    public final void F1(boolean z) {
        this.maskOutsidePreviewEnabled = z;
    }

    public final void F2(boolean z) {
        this.useSplitVideoSampling = z;
    }

    /* renamed from: G, reason: from getter */
    public final float getMaskOutsideVideoAlpha() {
        return this.maskOutsideVideoAlpha;
    }

    /* renamed from: G0, reason: from getter */
    public final int getStaticPlateTextureId() {
        return this.staticPlateTextureId;
    }

    public final void G1(float f) {
        this.maskOutsideVideoAlpha = f;
    }

    public final void G2(boolean z) {
        this.useStaticBgFgImages = z;
    }

    /* renamed from: H, reason: from getter */
    public final float getMaskSoftness() {
        return this.maskSoftness;
    }

    @Nullable
    /* renamed from: H0, reason: from getter */
    public final Surface getSurface() {
        return this.surface;
    }

    public final void H1(float f) {
        this.middleAlpha = f;
    }

    public final void H2(boolean z) {
        this.userMaskEffectEnabled = z;
    }

    /* renamed from: I, reason: from getter */
    public final float getMaskThreshold() {
        return this.maskThreshold;
    }

    @Nullable
    /* renamed from: I0, reason: from getter */
    public final SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public final void I1(int i) {
        this.originalFrameHeight = i;
    }

    public final void I2(boolean z) {
        this.userTextureWindowLocked = z;
    }

    /* renamed from: J, reason: from getter */
    public final float getMiddleAlpha() {
        return this.middleAlpha;
    }

    @NotNull
    /* renamed from: J0, reason: from getter */
    public final float[] getTexMatrix() {
        return this.texMatrix;
    }

    public final void J1(int i) {
        this.originalFrameWidth = i;
    }

    public final void J2(int i) {
        this.videoBufferHeight = i;
    }

    /* renamed from: K, reason: from getter */
    public final int getOriginalFrameHeight() {
        return this.originalFrameHeight;
    }

    /* renamed from: K0, reason: from getter */
    public final float getTopOverlayAlpha() {
        return this.topOverlayAlpha;
    }

    public final void K1(int i) {
        this.originalRotationDegrees = i;
    }

    public final void K2(int i) {
        this.videoBufferWidth = i;
    }

    /* renamed from: L, reason: from getter */
    public final int getOriginalFrameWidth() {
        return this.originalFrameWidth;
    }

    /* renamed from: L0, reason: from getter */
    public final int getTopOverlayTextureId() {
        return this.topOverlayTextureId;
    }

    public final void L1(boolean z) {
        this.outlineEffectEnabled = z;
    }

    public final void L2(int i) {
        this.videoRotationDegrees = i;
    }

    /* renamed from: M, reason: from getter */
    public final int getOriginalRotationDegrees() {
        return this.originalRotationDegrees;
    }

    /* renamed from: M0, reason: from getter */
    public final float getUnderVideoOverlayAlpha() {
        return this.underVideoOverlayAlpha;
    }

    public final void M1(@NotNull OutlineMaskParams outlineMaskParams) {
        Intrinsics.checkNotNullParameter(outlineMaskParams, "<set-?>");
        this.outlineParams = outlineMaskParams;
    }

    public final void M2(int i) {
        this.videoTextureId = i;
    }

    /* renamed from: N, reason: from getter */
    public final boolean getOutlineEffectEnabled() {
        return this.outlineEffectEnabled;
    }

    /* renamed from: N0, reason: from getter */
    public final int getUnderVideoOverlayTextureId() {
        return this.underVideoOverlayTextureId;
    }

    public final void N1(boolean z) {
        this.overlayPresentReady = z;
    }

    public final void N2(float f) {
        this.viewAspect = f;
    }

    @NotNull
    /* renamed from: O, reason: from getter */
    public final OutlineMaskParams getOutlineParams() {
        return this.outlineParams;
    }

    /* renamed from: O0, reason: from getter */
    public final boolean getUseSplitVideoSampling() {
        return this.useSplitVideoSampling;
    }

    public final void O1(int i) {
        this.overlayTextureId = i;
    }

    public final void O2(int i) {
        this.viewHeightPx = i;
    }

    /* renamed from: P, reason: from getter */
    public final boolean getOverlayPresentReady() {
        return this.overlayPresentReady;
    }

    /* renamed from: P0, reason: from getter */
    public final boolean getUseStaticBgFgImages() {
        return this.useStaticBgFgImages;
    }

    public final void P1(float f) {
        this.panX = f;
    }

    public final void P2(int i) {
        this.viewWidthPx = i;
    }

    /* renamed from: Q, reason: from getter */
    public final int getOverlayTextureId() {
        return this.overlayTextureId;
    }

    /* renamed from: Q0, reason: from getter */
    public final boolean getUserMaskEffectEnabled() {
        return this.userMaskEffectEnabled;
    }

    public final void Q1(float f) {
        this.panY = f;
    }

    public final void Q2(float f) {
        this.visibleHeight = f;
    }

    /* renamed from: R, reason: from getter */
    public final float getPanX() {
        return this.panX;
    }

    /* renamed from: R0, reason: from getter */
    public final boolean getUserTextureWindowLocked() {
        return this.userTextureWindowLocked;
    }

    public final void R1(boolean z) {
        this.pendingDefaultCenterPan = z;
    }

    public final void R2(float f) {
        this.visibleWidth = f;
    }

    /* renamed from: S, reason: from getter */
    public final float getPanY() {
        return this.panY;
    }

    /* renamed from: S0, reason: from getter */
    public final int getVideoBufferHeight() {
        return this.videoBufferHeight;
    }

    public final void S1(@Nullable Bitmap bitmap) {
        this.pendingMiddleBitmap = bitmap;
    }

    public final void S2(@NotNull PreviewWindowPolicy previewWindowPolicy) {
        Intrinsics.checkNotNullParameter(previewWindowPolicy, "<set-?>");
        this.windowPolicy = previewWindowPolicy;
    }

    /* renamed from: T, reason: from getter */
    public final boolean getPendingDefaultCenterPan() {
        return this.pendingDefaultCenterPan;
    }

    /* renamed from: T0, reason: from getter */
    public final int getVideoBufferWidth() {
        return this.videoBufferWidth;
    }

    public final void T1(@Nullable Bitmap bitmap) {
        this.pendingSlotBackBitmap = bitmap;
    }

    @Nullable
    /* renamed from: U, reason: from getter */
    public final Bitmap getPendingMiddleBitmap() {
        return this.pendingMiddleBitmap;
    }

    /* renamed from: U0, reason: from getter */
    public final int getVideoRotationDegrees() {
        return this.videoRotationDegrees;
    }

    public final void U1(@Nullable Bitmap bitmap) {
        this.pendingSlotBgMaskBitmap = bitmap;
    }

    @Nullable
    /* renamed from: V, reason: from getter */
    public final Bitmap getPendingSlotBackBitmap() {
        return this.pendingSlotBackBitmap;
    }

    /* renamed from: V0, reason: from getter */
    public final int getVideoTextureId() {
        return this.videoTextureId;
    }

    public final void V1(@Nullable Bitmap bitmap) {
        this.pendingSlotFgMaskBitmap = bitmap;
    }

    @Nullable
    /* renamed from: W, reason: from getter */
    public final Bitmap getPendingSlotBgMaskBitmap() {
        return this.pendingSlotBgMaskBitmap;
    }

    /* renamed from: W0, reason: from getter */
    public final float getViewAspect() {
        return this.viewAspect;
    }

    public final void W1(@Nullable Bitmap bitmap) {
        this.pendingStaticBgBitmap = bitmap;
    }

    @Nullable
    /* renamed from: X, reason: from getter */
    public final Bitmap getPendingSlotFgMaskBitmap() {
        return this.pendingSlotFgMaskBitmap;
    }

    /* renamed from: X0, reason: from getter */
    public final int getViewHeightPx() {
        return this.viewHeightPx;
    }

    public final void X1(@Nullable Bitmap bitmap) {
        this.pendingStaticFgBitmap = bitmap;
    }

    @Nullable
    /* renamed from: Y, reason: from getter */
    public final Bitmap getPendingStaticBgBitmap() {
        return this.pendingStaticBgBitmap;
    }

    /* renamed from: Y0, reason: from getter */
    public final int getViewWidthPx() {
        return this.viewWidthPx;
    }

    public final void Y1(@Nullable Bitmap bitmap) {
        this.pendingStaticPlateBitmap = bitmap;
    }

    @Nullable
    /* renamed from: Z, reason: from getter */
    public final Bitmap getPendingStaticFgBitmap() {
        return this.pendingStaticFgBitmap;
    }

    /* renamed from: Z0, reason: from getter */
    public final float getVisibleHeight() {
        return this.visibleHeight;
    }

    public final void Z1(@Nullable Bitmap bitmap) {
        this.pendingTopBitmap = bitmap;
    }

    /* renamed from: a, reason: from getter */
    public final float getBRingOffsetLeftPx() {
        return this.bRingOffsetLeftPx;
    }

    @Nullable
    /* renamed from: a0, reason: from getter */
    public final Bitmap getPendingStaticPlateBitmap() {
        return this.pendingStaticPlateBitmap;
    }

    /* renamed from: a1, reason: from getter */
    public final float getVisibleWidth() {
        return this.visibleWidth;
    }

    public final void a2(@Nullable Bitmap bitmap) {
        this.pendingUnderVideoBitmap = bitmap;
    }

    /* renamed from: b, reason: from getter */
    public final float getBRingOffsetTopPx() {
        return this.bRingOffsetTopPx;
    }

    @Nullable
    /* renamed from: b0, reason: from getter */
    public final Bitmap getPendingTopBitmap() {
        return this.pendingTopBitmap;
    }

    @NotNull
    /* renamed from: b1, reason: from getter */
    public final PreviewWindowPolicy getWindowPolicy() {
        return this.windowPolicy;
    }

    public final void b2(int i) {
        this.placeholderMaskTextureId = i;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Bitmap getBgMaskBitmapForLimitRect() {
        return this.bgMaskBitmapForLimitRect;
    }

    @Nullable
    /* renamed from: c0, reason: from getter */
    public final Bitmap getPendingUnderVideoBitmap() {
        return this.pendingUnderVideoBitmap;
    }

    /* renamed from: c1, reason: from getter */
    public final boolean getIsFusedStage() {
        return this.isFusedStage;
    }

    public final void c2(int i) {
        this.portraitFrameHeight = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getBgMaskTextureId() {
        return this.bgMaskTextureId;
    }

    /* renamed from: d0, reason: from getter */
    public final int getPlaceholderMaskTextureId() {
        return this.placeholderMaskTextureId;
    }

    public final void d1(float f) {
        this.bRingOffsetLeftPx = f;
    }

    public final void d2(int i) {
        this.portraitFrameWidth = i;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getBorderPlateDrawLogKey() {
        return this.borderPlateDrawLogKey;
    }

    /* renamed from: e0, reason: from getter */
    public final float getPortraitCenterX() {
        return this.portraitCenterX;
    }

    public final void e1(float f) {
        this.bRingOffsetTopPx = f;
    }

    public final void e2(int i) {
        this.portraitRotationDegrees = i;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getColdStartCompositeReady() {
        return this.coldStartCompositeReady;
    }

    /* renamed from: f0, reason: from getter */
    public final float getPortraitCenterY() {
        return this.portraitCenterY;
    }

    public final void f1(@Nullable Bitmap bitmap) {
        this.bgMaskBitmapForLimitRect = bitmap;
    }

    public final void f2(@NotNull PlayerPresentationShapeSpec playerPresentationShapeSpec) {
        Intrinsics.checkNotNullParameter(playerPresentationShapeSpec, "<set-?>");
        this.presentationShapeSpec = playerPresentationShapeSpec;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getColdStartDeferStaticOverlays() {
        return this.coldStartDeferStaticOverlays;
    }

    /* renamed from: g0, reason: from getter */
    public final int getPortraitFrameHeight() {
        return this.portraitFrameHeight;
    }

    public final void g1(int i) {
        this.bgMaskTextureId = i;
    }

    public final void g2(boolean z) {
        this.requireColdStartCompositeBeforePresent = z;
    }

    /* renamed from: h, reason: from getter */
    public final int getComposeFboId() {
        return this.composeFboId;
    }

    /* renamed from: h0, reason: from getter */
    public final int getPortraitFrameWidth() {
        return this.portraitFrameWidth;
    }

    public final void h1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.borderPlateDrawLogKey = str;
    }

    public final void h2(boolean z) {
        this.requireOverlayBeforePresent = z;
    }

    /* renamed from: i, reason: from getter */
    public final int getComposeFboTexId() {
        return this.composeFboTexId;
    }

    /* renamed from: i0, reason: from getter */
    public final int getPortraitRotationDegrees() {
        return this.portraitRotationDegrees;
    }

    public final void i1(boolean z) {
        this.coldStartCompositeReady = z;
    }

    public final void i2(boolean z) {
        this.requireRingBeforePresent = z;
    }

    /* renamed from: j, reason: from getter */
    public final float getContentAspect() {
        return this.contentAspect;
    }

    /* renamed from: j0, reason: from getter */
    public final float getPortraitScaleX() {
        return this.portraitScaleX;
    }

    public final void j1(boolean z) {
        this.coldStartDeferStaticOverlays = z;
    }

    public final void j2(@Nullable RingPreviewParams ringPreviewParams) {
        this.ringPreviewParams = ringPreviewParams;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getContentDirty() {
        return this.contentDirty;
    }

    /* renamed from: k0, reason: from getter */
    public final float getPortraitScaleY() {
        return this.portraitScaleY;
    }

    public final void k1(int i) {
        this.composeFboId = i;
    }

    public final void k2(float f) {
        this.slotBackOverlayAlpha = f;
    }

    /* renamed from: l, reason: from getter */
    public final int getContentHeightPx() {
        return this.contentHeightPx;
    }

    @NotNull
    /* renamed from: l0, reason: from getter */
    public final PlayerPresentationShapeSpec getPresentationShapeSpec() {
        return this.presentationShapeSpec;
    }

    public final void l1(int i) {
        this.composeFboTexId = i;
    }

    public final void l2(int i) {
        this.slotBackOverlayTextureId = i;
    }

    /* renamed from: m, reason: from getter */
    public final int getContentWidthPx() {
        return this.contentWidthPx;
    }

    /* renamed from: m0, reason: from getter */
    public final boolean getRequireColdStartCompositeBeforePresent() {
        return this.requireColdStartCompositeBeforePresent;
    }

    public final void m1(float f) {
        this.contentAspect = f;
    }

    public final void m2(boolean z) {
        this.standbyFrameAvailable = z;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final float[] getCutoutColorRgb() {
        return this.cutoutColorRgb;
    }

    /* renamed from: n0, reason: from getter */
    public final boolean getRequireOverlayBeforePresent() {
        return this.requireOverlayBeforePresent;
    }

    public final void n1(boolean z) {
        this.contentDirty = z;
    }

    public final void n2(@Nullable Surface surface) {
        this.standbySurface = surface;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getCutoutEnabled() {
        return this.cutoutEnabled;
    }

    /* renamed from: o0, reason: from getter */
    public final boolean getRequireRingBeforePresent() {
        return this.requireRingBeforePresent;
    }

    public final void o1(int i) {
        this.contentHeightPx = i;
    }

    public final void o2(@Nullable SurfaceTexture surfaceTexture) {
        this.standbySurfaceTexture = surfaceTexture;
    }

    /* renamed from: p, reason: from getter */
    public final int getDebugExportCaptureOutlineLogCount() {
        return this.debugExportCaptureOutlineLogCount;
    }

    @Nullable
    /* renamed from: p0, reason: from getter */
    public final RingPreviewParams getRingPreviewParams() {
        return this.ringPreviewParams;
    }

    public final void p1(int i) {
        this.contentWidthPx = i;
    }

    public final void p2(int i) {
        this.standbyVideoTextureId = i;
    }

    /* renamed from: q, reason: from getter */
    public final int getDebugExportFboClearLogCount() {
        return this.debugExportFboClearLogCount;
    }

    /* renamed from: q0, reason: from getter */
    public final float getScalePivotU() {
        return this.scalePivotU;
    }

    public final void q1(boolean z) {
        this.cutoutEnabled = z;
    }

    public final void q2(float f) {
        this.staticBgAlpha = f;
    }

    /* renamed from: r, reason: from getter */
    public final int getDebugFrameCount() {
        return this.debugFrameCount;
    }

    /* renamed from: r0, reason: from getter */
    public final float getScalePivotV() {
        return this.scalePivotV;
    }

    public final void r1(int i) {
        this.debugExportCaptureOutlineLogCount = i;
    }

    public final void r2(float f) {
        this.staticBgContentAspect = f;
    }

    /* renamed from: s, reason: from getter */
    public final int getDebugHybridDepthDrawLogCount() {
        return this.debugHybridDepthDrawLogCount;
    }

    /* renamed from: s0, reason: from getter */
    public final float getSlotBackOverlayAlpha() {
        return this.slotBackOverlayAlpha;
    }

    public final void s1(int i) {
        this.debugExportFboClearLogCount = i;
    }

    public final void s2(boolean z) {
        this.staticBgPortraitVideoMode = z;
    }

    /* renamed from: t, reason: from getter */
    public final int getDebugRingBindLogCount() {
        return this.debugRingBindLogCount;
    }

    /* renamed from: t0, reason: from getter */
    public final int getSlotBackOverlayTextureId() {
        return this.slotBackOverlayTextureId;
    }

    public final void t1(int i) {
        this.debugFrameCount = i;
    }

    public final void t2(int i) {
        this.staticBgTextureId = i;
    }

    /* renamed from: u, reason: from getter */
    public final int getDebugSkipBgLogCount() {
        return this.debugSkipBgLogCount;
    }

    /* renamed from: u0, reason: from getter */
    public final boolean getStandbyFrameAvailable() {
        return this.standbyFrameAvailable;
    }

    public final void u1(int i) {
        this.debugHybridDepthDrawLogCount = i;
    }

    public final void u2(float f) {
        this.staticFgAlpha = f;
    }

    /* renamed from: v, reason: from getter */
    public final boolean getDepthEffectEnabled() {
        return this.depthEffectEnabled;
    }

    @Nullable
    /* renamed from: v0, reason: from getter */
    public final Surface getStandbySurface() {
        return this.standbySurface;
    }

    public final void v1(int i) {
        this.debugRingBindLogCount = i;
    }

    public final void v2(float f) {
        this.staticFgContentAspect = f;
    }

    /* renamed from: w, reason: from getter */
    public final boolean getExportFboCaptureActive() {
        return this.exportFboCaptureActive;
    }

    @Nullable
    /* renamed from: w0, reason: from getter */
    public final SurfaceTexture getStandbySurfaceTexture() {
        return this.standbySurfaceTexture;
    }

    public final void w1(int i) {
        this.debugSkipBgLogCount = i;
    }

    public final void w2(int i) {
        this.staticFgTextureId = i;
    }

    /* renamed from: x, reason: from getter */
    public final int getFgMaskTextureId() {
        return this.fgMaskTextureId;
    }

    /* renamed from: x0, reason: from getter */
    public final int getStandbyVideoTextureId() {
        return this.standbyVideoTextureId;
    }

    public final void x1(boolean z) {
        this.depthEffectEnabled = z;
    }

    public final void x2(float f) {
        this.staticPlateAlpha = f;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final AtomicBoolean getFrameAvailable() {
        return this.frameAvailable;
    }

    /* renamed from: y0, reason: from getter */
    public final float getStaticBgAlpha() {
        return this.staticBgAlpha;
    }

    public final void y1(boolean z) {
        this.exportFboCaptureActive = z;
    }

    public final void y2(int i) {
        this.staticPlateTextureId = i;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getFusedLeftHalfBgMode() {
        return this.fusedLeftHalfBgMode;
    }

    /* renamed from: z0, reason: from getter */
    public final float getStaticBgContentAspect() {
        return this.staticBgContentAspect;
    }

    public final void z1(int i) {
        this.fgMaskTextureId = i;
    }

    public final void z2(@Nullable Surface surface) {
        this.surface = surface;
    }
}
