package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.TemplateLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bo\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\r\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u0010/\u001a\u00020\r\u0012\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0006\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b8\u00109J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u00107J\u0010\u0010=\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b=\u00107J\u0010\u0010>\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b>\u00107J\u0010\u0010?\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b?\u00107J\u0010\u0010@\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b@\u00107J\u0010\u0010A\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bC\u0010BJ\u0010\u0010D\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bD\u0010BJ\u0010\u0010E\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bE\u00107J\u0010\u0010F\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bF\u00107J\u0010\u0010G\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\bI\u0010HJ\u0010\u0010J\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\bJ\u0010HJ\u0010\u0010K\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bK\u00109J\u0010\u0010L\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bL\u00109J\u0010\u0010M\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bM\u00107J\u0010\u0010N\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bN\u0010BJ\u0010\u0010O\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bO\u00107J\u0010\u0010P\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bP\u00107J\u0016\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\bQ\u0010;J\u0012\u0010R\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bR\u0010SJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bT\u00107J\u0012\u0010U\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bU\u00107J\u0012\u0010V\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u00107J\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u00107J\u0012\u0010X\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bX\u00107J\u0012\u0010Y\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bY\u00107J\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\bZ\u0010;J\u0012\u0010[\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0012\u0010]\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b]\u00107J\u0012\u0010^\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u00107J\u0012\u0010_\u001a\u0004\u0018\u00010*HÆ\u0003¢\u0006\u0004\b_\u0010`J\u0012\u0010a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\ba\u00107J\u0012\u0010b\u001a\u0004\u0018\u00010-HÆ\u0003¢\u0006\u0004\bb\u0010cJ\u0010\u0010d\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bd\u0010BJ\u0016\u0010e\u001a\b\u0012\u0004\u0012\u0002000\u0006HÆ\u0003¢\u0006\u0004\be\u0010;J\u0012\u0010f\u001a\u0004\u0018\u000102HÆ\u0003¢\u0006\u0004\bf\u0010gJÖ\u0003\u0010h\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\r2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00062\n\b\u0002\u00103\u001a\u0004\u0018\u000102HÆ\u0001¢\u0006\u0004\bh\u0010iJ\u0010\u0010j\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bj\u00107J\u0010\u0010k\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bk\u00109J\u001a\u0010m\u001a\u00020\r2\b\u0010l\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bm\u0010nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010o\u001a\u0004\bp\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010q\u001a\u0004\br\u00109R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010s\u001a\u0004\bt\u0010;R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010o\u001a\u0004\bu\u00107R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010o\u001a\u0004\bv\u00107R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010o\u001a\u0004\bw\u00107R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010o\u001a\u0004\bx\u00107R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010o\u001a\u0004\by\u00107R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010z\u001a\u0004\b{\u0010BR\u001a\u0010\u000f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010z\u001a\u0004\b|\u0010BR\u001a\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010z\u001a\u0004\b}\u0010BR\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010o\u001a\u0004\b~\u00107R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010o\u001a\u0004\b\u007f\u00107R\u001c\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0014\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010HR\u001c\u0010\u0015\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0015\u0010\u0080\u0001\u001a\u0005\b\u0082\u0001\u0010HR\u001c\u0010\u0016\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0016\u0010\u0080\u0001\u001a\u0005\b\u0083\u0001\u0010HR\u001b\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0017\u0010q\u001a\u0005\b\u0084\u0001\u00109R\u001b\u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0018\u0010q\u001a\u0005\b\u0085\u0001\u00109R\u001b\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0019\u0010o\u001a\u0005\b\u0086\u0001\u00107R\u001b\u0010\u001a\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001a\u0010z\u001a\u0005\b\u0087\u0001\u0010BR\u001b\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001b\u0010o\u001a\u0005\b\u0088\u0001\u00107R\u001b\u0010\u001c\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001c\u0010o\u001a\u0005\b\u0089\u0001\u00107R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001d\u0010s\u001a\u0005\b\u008a\u0001\u0010;R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001e\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u0010SR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001f\u0010o\u001a\u0005\b\u008d\u0001\u00107R\u001d\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b \u0010o\u001a\u0005\b\u008e\u0001\u00107R\u001d\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b!\u0010o\u001a\u0005\b\u008f\u0001\u00107R\u001d\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\"\u0010o\u001a\u0005\b\u0090\u0001\u00107R\u001d\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b#\u0010o\u001a\u0005\b\u0091\u0001\u00107R\u001d\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010o\u001a\u0005\b\u0092\u0001\u00107R!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0004\b%\u0010s\u001a\u0005\b\u0093\u0001\u0010;R\u001e\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010\\R\u001d\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b(\u0010o\u001a\u0005\b\u0096\u0001\u00107R\u001d\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b)\u0010o\u001a\u0005\b\u0097\u0001\u00107R\u001e\u0010+\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b+\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010`R\u001d\u0010,\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b,\u0010o\u001a\u0005\b\u009a\u0001\u00107R\u001e\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b.\u0010\u009b\u0001\u001a\u0005\b\u009c\u0001\u0010cR\u001b\u0010/\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b/\u0010z\u001a\u0005\b\u009d\u0001\u0010BR!\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0004\b1\u0010s\u001a\u0005\b\u009e\u0001\u0010;R\u001e\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b3\u0010\u009f\u0001\u001a\u0005\b \u0001\u0010g¨\u0006¡\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;", "", "", "relatedId", "", "maxCount", "", "src", "mask", "bgMask", "fgMask", "videoFgMask", OutlinedTextFieldKt.BorderId, "", "dof", "cutout", "edgeLimit", "bgColor", "bgShadeMask", "", "contentScale", "contentTranslateX", "contentTranslateY", "contentViewWidth", "contentViewHeight", "dofBitmapPath", "userImageReplaced", "bgPath", "fgPath", "covers", "motionEnabled", "mediaType", "portraitSplitVideoPath", "videoMaskUri", "videoStrokeMaskUri", "videoFusedUri", "videoFusionModeName", "palette", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "rect", "titleId", "text", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;", "textOverlay", "widgetId", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageMatchedInfo;", "matched", "locked", "Lcom/oplus/aiunit/vision/zum;", "guideLines", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;", "stroke", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;FFFIILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageMatchedInfo;ZLjava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "component7", "component8", "component9", "()Z", "component10", "component11", "component12", "component13", "component14", "()F", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()Ljava/lang/Boolean;", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "component33", "component34", "component35", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;", "component36", "component37", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageMatchedInfo;", "component38", "component39", "component40", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;", "copy", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;FFFIILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageMatchedInfo;ZLjava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;", "toString", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRelatedId", "I", "getMaxCount", "Ljava/util/List;", "getSrc", "getMask", "getBgMask", "getFgMask", "getVideoFgMask", "getBorder", "Z", "getDof", "getCutout", "getEdgeLimit", "getBgColor", "getBgShadeMask", UserInfo.SEX_FEMALE, "getContentScale", "getContentTranslateX", "getContentTranslateY", "getContentViewWidth", "getContentViewHeight", "getDofBitmapPath", "getUserImageReplaced", "getBgPath", "getFgPath", "getCovers", "Ljava/lang/Boolean;", "getMotionEnabled", "getMediaType", "getPortraitSplitVideoPath", "getVideoMaskUri", "getVideoStrokeMaskUri", "getVideoFusedUri", "getVideoFusionModeName", "getPalette", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "getRect", "getTitleId", "getText", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;", "getTextOverlay", "getWidgetId", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageMatchedInfo;", "getMatched", "getLocked", "getGuideLines", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;", "getStroke", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ImageContentItem {
    public static final int $stable = 8;

    @SerializedName("bgColor")
    @NotNull
    private final String bgColor;

    @SerializedName("bgMask")
    @NotNull
    private final String bgMask;

    @SerializedName("bgPath")
    @NotNull
    private final String bgPath;

    @SerializedName("bgShadeMask")
    @NotNull
    private final String bgShadeMask;

    @SerializedName(OutlinedTextFieldKt.BorderId)
    @NotNull
    private final String border;

    @SerializedName("contentScale")
    private final float contentScale;

    @SerializedName("contentTranslateX")
    private final float contentTranslateX;

    @SerializedName("contentTranslateY")
    private final float contentTranslateY;

    @SerializedName("contentViewHeight")
    private final int contentViewHeight;

    @SerializedName("contentViewWidth")
    private final int contentViewWidth;

    @SerializedName("covers")
    @NotNull
    private final List<String> covers;

    @SerializedName("cutoutEnabled")
    private final boolean cutout;

    @SerializedName("dof")
    private final boolean dof;

    @SerializedName("dofBitmapPath")
    @NotNull
    private final String dofBitmapPath;

    @SerializedName("edgeLimit")
    private final boolean edgeLimit;

    @SerializedName("fgMask")
    @NotNull
    private final String fgMask;

    @SerializedName("fgPath")
    @NotNull
    private final String fgPath;

    @SerializedName("guideLines")
    @NotNull
    private final List<TemplateLine> guideLines;

    @SerializedName("locked")
    private final boolean locked;

    @SerializedName("mask")
    @NotNull
    private final String mask;

    @SerializedName("matched")
    @Nullable
    private final ImageMatchedInfo matched;

    @SerializedName("maxCount")
    private final int maxCount;

    @SerializedName("mediaType")
    @Nullable
    private final String mediaType;

    @SerializedName("motionEnabled")
    @Nullable
    private final Boolean motionEnabled;

    @SerializedName("palette")
    @NotNull
    private final List<String> palette;

    @SerializedName("portraitSplitVideoPath")
    @Nullable
    private final String portraitSplitVideoPath;

    @SerializedName("rect")
    @Nullable
    private final TemplateRect rect;

    @SerializedName("relatedId")
    @Nullable
    private final String relatedId;

    @SerializedName("src")
    @NotNull
    private final List<String> src;

    @SerializedName("stroke")
    @Nullable
    private final ImageStrokePersist stroke;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName("textOverlay")
    @Nullable
    private final ImageTextOverlay textOverlay;

    @SerializedName("titleId")
    @Nullable
    private final String titleId;

    @SerializedName("userImageReplaced")
    private final boolean userImageReplaced;

    @SerializedName("videoFgMask")
    @NotNull
    private final String videoFgMask;

    @SerializedName("videoFusedUri")
    @Nullable
    private final String videoFusedUri;

    @SerializedName("videoFusionModeName")
    @Nullable
    private final String videoFusionModeName;

    @SerializedName("videoMaskUri")
    @Nullable
    private final String videoMaskUri;

    @SerializedName("videoStrokeMaskUri")
    @Nullable
    private final String videoStrokeMaskUri;

    @SerializedName("widgetId")
    @Nullable
    private final String widgetId;

    public ImageContentItem() {
        this(null, 0, null, null, null, null, null, null, false, false, false, null, null, 0.0f, 0.0f, 0.0f, 0, 0, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, -1, 255, null);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getCutout() {
        return this.cutout;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getEdgeLimit() {
        return this.edgeLimit;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    /* renamed from: component14, reason: from getter */
    public final float getContentScale() {
        return this.contentScale;
    }

    /* renamed from: component15, reason: from getter */
    public final float getContentTranslateX() {
        return this.contentTranslateX;
    }

    /* renamed from: component16, reason: from getter */
    public final float getContentTranslateY() {
        return this.contentTranslateY;
    }

    /* renamed from: component17, reason: from getter */
    public final int getContentViewWidth() {
        return this.contentViewWidth;
    }

    /* renamed from: component18, reason: from getter */
    public final int getContentViewHeight() {
        return this.contentViewHeight;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final String getDofBitmapPath() {
        return this.dofBitmapPath;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    /* renamed from: component20, reason: from getter */
    public final boolean getUserImageReplaced() {
        return this.userImageReplaced;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final String getBgPath() {
        return this.bgPath;
    }

    @NotNull
    /* renamed from: component22, reason: from getter */
    public final String getFgPath() {
        return this.fgPath;
    }

    @NotNull
    public final List<String> component23() {
        return this.covers;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final Boolean getMotionEnabled() {
        return this.motionEnabled;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final String getPortraitSplitVideoPath() {
        return this.portraitSplitVideoPath;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final String getVideoMaskUri() {
        return this.videoMaskUri;
    }

    @Nullable
    /* renamed from: component28, reason: from getter */
    public final String getVideoStrokeMaskUri() {
        return this.videoStrokeMaskUri;
    }

    @Nullable
    /* renamed from: component29, reason: from getter */
    public final String getVideoFusedUri() {
        return this.videoFusedUri;
    }

    @NotNull
    public final List<String> component3() {
        return this.src;
    }

    @Nullable
    /* renamed from: component30, reason: from getter */
    public final String getVideoFusionModeName() {
        return this.videoFusionModeName;
    }

    @NotNull
    public final List<String> component31() {
        return this.palette;
    }

    @Nullable
    /* renamed from: component32, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    /* renamed from: component33, reason: from getter */
    public final String getTitleId() {
        return this.titleId;
    }

    @Nullable
    /* renamed from: component34, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component35, reason: from getter */
    public final ImageTextOverlay getTextOverlay() {
        return this.textOverlay;
    }

    @Nullable
    /* renamed from: component36, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @Nullable
    /* renamed from: component37, reason: from getter */
    public final ImageMatchedInfo getMatched() {
        return this.matched;
    }

    /* renamed from: component38, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    @NotNull
    public final List<TemplateLine> component39() {
        return this.guideLines;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getMask() {
        return this.mask;
    }

    @Nullable
    /* renamed from: component40, reason: from getter */
    public final ImageStrokePersist getStroke() {
        return this.stroke;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getBgMask() {
        return this.bgMask;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getFgMask() {
        return this.fgMask;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getVideoFgMask() {
        return this.videoFgMask;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getBorder() {
        return this.border;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getDof() {
        return this.dof;
    }

    @NotNull
    public final ImageContentItem copy(@Nullable String relatedId, int maxCount, @NotNull List<String> src, @NotNull String mask, @NotNull String bgMask, @NotNull String fgMask, @NotNull String videoFgMask, @NotNull String border, boolean dof, boolean cutout, boolean edgeLimit, @NotNull String bgColor, @NotNull String bgShadeMask, float contentScale, float contentTranslateX, float contentTranslateY, int contentViewWidth, int contentViewHeight, @NotNull String dofBitmapPath, boolean userImageReplaced, @NotNull String bgPath, @NotNull String fgPath, @NotNull List<String> covers, @Nullable Boolean motionEnabled, @Nullable String mediaType, @Nullable String portraitSplitVideoPath, @Nullable String videoMaskUri, @Nullable String videoStrokeMaskUri, @Nullable String videoFusedUri, @Nullable String videoFusionModeName, @NotNull List<String> palette, @Nullable TemplateRect rect, @Nullable String titleId, @Nullable String text, @Nullable ImageTextOverlay textOverlay, @Nullable String widgetId, @Nullable ImageMatchedInfo matched, boolean locked, @NotNull List<TemplateLine> guideLines, @Nullable ImageStrokePersist stroke) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(bgMask, "bgMask");
        Intrinsics.checkNotNullParameter(fgMask, "fgMask");
        Intrinsics.checkNotNullParameter(videoFgMask, "videoFgMask");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(dofBitmapPath, "dofBitmapPath");
        Intrinsics.checkNotNullParameter(bgPath, "bgPath");
        Intrinsics.checkNotNullParameter(fgPath, "fgPath");
        Intrinsics.checkNotNullParameter(covers, "covers");
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        return new ImageContentItem(relatedId, maxCount, src, mask, bgMask, fgMask, videoFgMask, border, dof, cutout, edgeLimit, bgColor, bgShadeMask, contentScale, contentTranslateX, contentTranslateY, contentViewWidth, contentViewHeight, dofBitmapPath, userImageReplaced, bgPath, fgPath, covers, motionEnabled, mediaType, portraitSplitVideoPath, videoMaskUri, videoStrokeMaskUri, videoFusedUri, videoFusionModeName, palette, rect, titleId, text, textOverlay, widgetId, matched, locked, guideLines, stroke);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageContentItem)) {
            return false;
        }
        ImageContentItem imageContentItem = (ImageContentItem) other;
        return Intrinsics.areEqual(this.relatedId, imageContentItem.relatedId) && this.maxCount == imageContentItem.maxCount && Intrinsics.areEqual(this.src, imageContentItem.src) && Intrinsics.areEqual(this.mask, imageContentItem.mask) && Intrinsics.areEqual(this.bgMask, imageContentItem.bgMask) && Intrinsics.areEqual(this.fgMask, imageContentItem.fgMask) && Intrinsics.areEqual(this.videoFgMask, imageContentItem.videoFgMask) && Intrinsics.areEqual(this.border, imageContentItem.border) && this.dof == imageContentItem.dof && this.cutout == imageContentItem.cutout && this.edgeLimit == imageContentItem.edgeLimit && Intrinsics.areEqual(this.bgColor, imageContentItem.bgColor) && Intrinsics.areEqual(this.bgShadeMask, imageContentItem.bgShadeMask) && Float.compare(this.contentScale, imageContentItem.contentScale) == 0 && Float.compare(this.contentTranslateX, imageContentItem.contentTranslateX) == 0 && Float.compare(this.contentTranslateY, imageContentItem.contentTranslateY) == 0 && this.contentViewWidth == imageContentItem.contentViewWidth && this.contentViewHeight == imageContentItem.contentViewHeight && Intrinsics.areEqual(this.dofBitmapPath, imageContentItem.dofBitmapPath) && this.userImageReplaced == imageContentItem.userImageReplaced && Intrinsics.areEqual(this.bgPath, imageContentItem.bgPath) && Intrinsics.areEqual(this.fgPath, imageContentItem.fgPath) && Intrinsics.areEqual(this.covers, imageContentItem.covers) && Intrinsics.areEqual(this.motionEnabled, imageContentItem.motionEnabled) && Intrinsics.areEqual(this.mediaType, imageContentItem.mediaType) && Intrinsics.areEqual(this.portraitSplitVideoPath, imageContentItem.portraitSplitVideoPath) && Intrinsics.areEqual(this.videoMaskUri, imageContentItem.videoMaskUri) && Intrinsics.areEqual(this.videoStrokeMaskUri, imageContentItem.videoStrokeMaskUri) && Intrinsics.areEqual(this.videoFusedUri, imageContentItem.videoFusedUri) && Intrinsics.areEqual(this.videoFusionModeName, imageContentItem.videoFusionModeName) && Intrinsics.areEqual(this.palette, imageContentItem.palette) && Intrinsics.areEqual(this.rect, imageContentItem.rect) && Intrinsics.areEqual(this.titleId, imageContentItem.titleId) && Intrinsics.areEqual(this.text, imageContentItem.text) && Intrinsics.areEqual(this.textOverlay, imageContentItem.textOverlay) && Intrinsics.areEqual(this.widgetId, imageContentItem.widgetId) && Intrinsics.areEqual(this.matched, imageContentItem.matched) && this.locked == imageContentItem.locked && Intrinsics.areEqual(this.guideLines, imageContentItem.guideLines) && Intrinsics.areEqual(this.stroke, imageContentItem.stroke);
    }

    @NotNull
    public final String getBgColor() {
        return this.bgColor;
    }

    @NotNull
    public final String getBgMask() {
        return this.bgMask;
    }

    @NotNull
    public final String getBgPath() {
        return this.bgPath;
    }

    @NotNull
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    @NotNull
    public final String getBorder() {
        return this.border;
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

    public final int getContentViewHeight() {
        return this.contentViewHeight;
    }

    public final int getContentViewWidth() {
        return this.contentViewWidth;
    }

    @NotNull
    public final List<String> getCovers() {
        return this.covers;
    }

    public final boolean getCutout() {
        return this.cutout;
    }

    public final boolean getDof() {
        return this.dof;
    }

    @NotNull
    public final String getDofBitmapPath() {
        return this.dofBitmapPath;
    }

    public final boolean getEdgeLimit() {
        return this.edgeLimit;
    }

    @NotNull
    public final String getFgMask() {
        return this.fgMask;
    }

    @NotNull
    public final String getFgPath() {
        return this.fgPath;
    }

    @NotNull
    public final List<TemplateLine> getGuideLines() {
        return this.guideLines;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    @NotNull
    public final String getMask() {
        return this.mask;
    }

    @Nullable
    public final ImageMatchedInfo getMatched() {
        return this.matched;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    @Nullable
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    public final Boolean getMotionEnabled() {
        return this.motionEnabled;
    }

    @NotNull
    public final List<String> getPalette() {
        return this.palette;
    }

    @Nullable
    public final String getPortraitSplitVideoPath() {
        return this.portraitSplitVideoPath;
    }

    @Nullable
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    public final List<String> getSrc() {
        return this.src;
    }

    @Nullable
    public final ImageStrokePersist getStroke() {
        return this.stroke;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final ImageTextOverlay getTextOverlay() {
        return this.textOverlay;
    }

    @Nullable
    public final String getTitleId() {
        return this.titleId;
    }

    public final boolean getUserImageReplaced() {
        return this.userImageReplaced;
    }

    @NotNull
    public final String getVideoFgMask() {
        return this.videoFgMask;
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

    public int hashCode() {
        String str = this.relatedId;
        int iHashCode = (((((((((((((((((((((((((((((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.maxCount)) * 31) + this.src.hashCode()) * 31) + this.mask.hashCode()) * 31) + this.bgMask.hashCode()) * 31) + this.fgMask.hashCode()) * 31) + this.videoFgMask.hashCode()) * 31) + this.border.hashCode()) * 31) + Boolean.hashCode(this.dof)) * 31) + Boolean.hashCode(this.cutout)) * 31) + Boolean.hashCode(this.edgeLimit)) * 31) + this.bgColor.hashCode()) * 31) + this.bgShadeMask.hashCode()) * 31) + Float.hashCode(this.contentScale)) * 31) + Float.hashCode(this.contentTranslateX)) * 31) + Float.hashCode(this.contentTranslateY)) * 31) + Integer.hashCode(this.contentViewWidth)) * 31) + Integer.hashCode(this.contentViewHeight)) * 31) + this.dofBitmapPath.hashCode()) * 31) + Boolean.hashCode(this.userImageReplaced)) * 31) + this.bgPath.hashCode()) * 31) + this.fgPath.hashCode()) * 31) + this.covers.hashCode()) * 31;
        Boolean bool = this.motionEnabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.mediaType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.portraitSplitVideoPath;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.videoMaskUri;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.videoStrokeMaskUri;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.videoFusedUri;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.videoFusionModeName;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.palette.hashCode()) * 31;
        TemplateRect templateRect = this.rect;
        int iHashCode9 = (iHashCode8 + (templateRect == null ? 0 : templateRect.hashCode())) * 31;
        String str8 = this.titleId;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.text;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ImageTextOverlay imageTextOverlay = this.textOverlay;
        int iHashCode12 = (iHashCode11 + (imageTextOverlay == null ? 0 : imageTextOverlay.hashCode())) * 31;
        String str10 = this.widgetId;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        ImageMatchedInfo imageMatchedInfo = this.matched;
        int iHashCode14 = (((((iHashCode13 + (imageMatchedInfo == null ? 0 : imageMatchedInfo.hashCode())) * 31) + Boolean.hashCode(this.locked)) * 31) + this.guideLines.hashCode()) * 31;
        ImageStrokePersist imageStrokePersist = this.stroke;
        return iHashCode14 + (imageStrokePersist != null ? imageStrokePersist.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageContentItem(relatedId=" + this.relatedId + ", maxCount=" + this.maxCount + ", src=" + this.src + ", mask=" + this.mask + ", bgMask=" + this.bgMask + ", fgMask=" + this.fgMask + ", videoFgMask=" + this.videoFgMask + ", border=" + this.border + ", dof=" + this.dof + ", cutout=" + this.cutout + ", edgeLimit=" + this.edgeLimit + ", bgColor=" + this.bgColor + ", bgShadeMask=" + this.bgShadeMask + ", contentScale=" + this.contentScale + ", contentTranslateX=" + this.contentTranslateX + ", contentTranslateY=" + this.contentTranslateY + ", contentViewWidth=" + this.contentViewWidth + ", contentViewHeight=" + this.contentViewHeight + ", dofBitmapPath=" + this.dofBitmapPath + ", userImageReplaced=" + this.userImageReplaced + ", bgPath=" + this.bgPath + ", fgPath=" + this.fgPath + ", covers=" + this.covers + ", motionEnabled=" + this.motionEnabled + ", mediaType=" + this.mediaType + ", portraitSplitVideoPath=" + this.portraitSplitVideoPath + ", videoMaskUri=" + this.videoMaskUri + ", videoStrokeMaskUri=" + this.videoStrokeMaskUri + ", videoFusedUri=" + this.videoFusedUri + ", videoFusionModeName=" + this.videoFusionModeName + ", palette=" + this.palette + ", rect=" + this.rect + ", titleId=" + this.titleId + ", text=" + this.text + ", textOverlay=" + this.textOverlay + ", widgetId=" + this.widgetId + ", matched=" + this.matched + ", locked=" + this.locked + ", guideLines=" + this.guideLines + ", stroke=" + this.stroke + ")";
    }

    public ImageContentItem(@Nullable String str, int i, @NotNull List<String> src, @NotNull String mask, @NotNull String bgMask, @NotNull String fgMask, @NotNull String videoFgMask, @NotNull String border, boolean z, boolean z2, boolean z3, @NotNull String bgColor, @NotNull String bgShadeMask, float f, float f2, float f3, int i2, int i3, @NotNull String dofBitmapPath, boolean z4, @NotNull String bgPath, @NotNull String fgPath, @NotNull List<String> covers, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull List<String> palette, @Nullable TemplateRect templateRect, @Nullable String str8, @Nullable String str9, @Nullable ImageTextOverlay imageTextOverlay, @Nullable String str10, @Nullable ImageMatchedInfo imageMatchedInfo, boolean z5, @NotNull List<TemplateLine> guideLines, @Nullable ImageStrokePersist imageStrokePersist) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(bgMask, "bgMask");
        Intrinsics.checkNotNullParameter(fgMask, "fgMask");
        Intrinsics.checkNotNullParameter(videoFgMask, "videoFgMask");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(dofBitmapPath, "dofBitmapPath");
        Intrinsics.checkNotNullParameter(bgPath, "bgPath");
        Intrinsics.checkNotNullParameter(fgPath, "fgPath");
        Intrinsics.checkNotNullParameter(covers, "covers");
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        this.relatedId = str;
        this.maxCount = i;
        this.src = src;
        this.mask = mask;
        this.bgMask = bgMask;
        this.fgMask = fgMask;
        this.videoFgMask = videoFgMask;
        this.border = border;
        this.dof = z;
        this.cutout = z2;
        this.edgeLimit = z3;
        this.bgColor = bgColor;
        this.bgShadeMask = bgShadeMask;
        this.contentScale = f;
        this.contentTranslateX = f2;
        this.contentTranslateY = f3;
        this.contentViewWidth = i2;
        this.contentViewHeight = i3;
        this.dofBitmapPath = dofBitmapPath;
        this.userImageReplaced = z4;
        this.bgPath = bgPath;
        this.fgPath = fgPath;
        this.covers = covers;
        this.motionEnabled = bool;
        this.mediaType = str2;
        this.portraitSplitVideoPath = str3;
        this.videoMaskUri = str4;
        this.videoStrokeMaskUri = str5;
        this.videoFusedUri = str6;
        this.videoFusionModeName = str7;
        this.palette = palette;
        this.rect = templateRect;
        this.titleId = str8;
        this.text = str9;
        this.textOverlay = imageTextOverlay;
        this.widgetId = str10;
        this.matched = imageMatchedInfo;
        this.locked = z5;
        this.guideLines = guideLines;
        this.stroke = imageStrokePersist;
    }

    public /* synthetic */ ImageContentItem(String str, int i, List list, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, String str7, String str8, float f, float f2, float f3, int i2, int i3, String str9, boolean z4, String str10, String str11, List list2, Boolean bool, String str12, String str13, String str14, String str15, String str16, String str17, List list3, TemplateRect templateRect, String str18, String str19, ImageTextOverlay imageTextOverlay, String str20, ImageMatchedInfo imageMatchedInfo, boolean z5, List list4, ImageStrokePersist imageStrokePersist, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? 1 : i, (i4 & 4) != 0 ? CollectionsKt.emptyList() : list, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? "" : str4, (i4 & 64) != 0 ? "" : str5, (i4 & 128) != 0 ? "" : str6, (i4 & 256) != 0 ? false : z, (i4 & 512) != 0 ? false : z2, (i4 & 1024) == 0 ? z3 : true, (i4 & 2048) != 0 ? "#000000" : str7, (i4 & 4096) != 0 ? "" : str8, (i4 & 8192) != 0 ? 1.0f : f, (i4 & 16384) != 0 ? 0.0f : f2, (i4 & 32768) == 0 ? f3 : 0.0f, (i4 & 65536) != 0 ? 0 : i2, (i4 & 131072) != 0 ? 0 : i3, (i4 & 262144) != 0 ? "" : str9, (i4 & 524288) != 0 ? false : z4, (i4 & 1048576) != 0 ? "" : str10, (i4 & 2097152) == 0 ? str11 : "", (i4 & 4194304) != 0 ? CollectionsKt.emptyList() : list2, (i4 & 8388608) != 0 ? null : bool, (i4 & 16777216) != 0 ? null : str12, (i4 & 33554432) != 0 ? null : str13, (i4 & 67108864) != 0 ? null : str14, (i4 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : str15, (i4 & 268435456) != 0 ? null : str16, (i4 & 536870912) != 0 ? null : str17, (i4 & 1073741824) != 0 ? CollectionsKt.emptyList() : list3, (i4 & Integer.MIN_VALUE) != 0 ? null : templateRect, (i5 & 1) != 0 ? null : str18, (i5 & 2) != 0 ? null : str19, (i5 & 4) != 0 ? null : imageTextOverlay, (i5 & 8) != 0 ? null : str20, (i5 & 16) != 0 ? null : imageMatchedInfo, (i5 & 32) != 0 ? false : z5, (i5 & 64) != 0 ? CollectionsKt.emptyList() : list4, (i5 & 128) != 0 ? null : imageStrokePersist);
    }
}
