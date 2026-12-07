package com.heytap.health.settings.watch.sporthealthsettings.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.oplus.aiunit.vision.c74;
import com.oplus.aiunit.vision.dxb;
import com.oplus.aiunit.vision.evj;
import com.oplus.aiunit.vision.flb;
import com.oplus.aiunit.vision.fw0;
import com.oplus.aiunit.vision.gq2;
import com.oplus.aiunit.vision.h3l;
import com.oplus.aiunit.vision.hkf;
import com.oplus.aiunit.vision.hrd;
import com.oplus.aiunit.vision.hxj;
import com.oplus.aiunit.vision.hyk;
import com.oplus.aiunit.vision.is;
import com.oplus.aiunit.vision.ivl;
import com.oplus.aiunit.vision.jr;
import com.oplus.aiunit.vision.jyk;
import com.oplus.aiunit.vision.ktb;
import com.oplus.aiunit.vision.l9j;
import com.oplus.aiunit.vision.msc;
import com.oplus.aiunit.vision.o77;
import com.oplus.aiunit.vision.os;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.qe7;
import com.oplus.aiunit.vision.qrg;
import com.oplus.aiunit.vision.qvh;
import com.oplus.aiunit.vision.s0;
import com.oplus.aiunit.vision.thl;
import com.oplus.aiunit.vision.uyp;
import com.oplus.aiunit.vision.v12;
import com.oplus.aiunit.vision.v1k;
import com.oplus.aiunit.vision.w12;
import com.oplus.aiunit.vision.wh6;
import com.oplus.aiunit.vision.x42;
import com.oplus.aiunit.vision.xcl;
import com.oplus.aiunit.vision.zyk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bI\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bG\b\u0087\b\u0018\u00002\u00020\u0001BÛ\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010'\u001a\u00020&\u0012\b\b\u0002\u0010)\u001a\u00020(\u0012\b\b\u0002\u0010+\u001a\u00020*\u0012\b\b\u0002\u0010-\u001a\u00020,\u0012\b\b\u0002\u0010/\u001a\u00020.\u0012\b\b\u0002\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u000202\u0012\b\b\u0002\u00105\u001a\u000204\u0012\b\b\u0002\u00107\u001a\u000206\u0012\b\b\u0002\u00109\u001a\u000208\u0012\b\b\u0002\u0010;\u001a\u00020:\u0012\b\b\u0002\u0010=\u001a\u00020<\u0012\b\b\u0002\u0010?\u001a\u00020>\u0012\b\b\u0002\u0010A\u001a\u00020@\u0012\b\b\u0002\u0010C\u001a\u00020B\u0012\b\b\u0002\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0010\u0010L\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0010\u0010V\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bV\u0010WJ\u0010\u0010X\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bX\u0010YJ\u0010\u0010Z\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b\\\u0010]J\u0010\u0010^\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b^\u0010_J\u0010\u0010`\u001a\u00020\u001aHÆ\u0003¢\u0006\u0004\b`\u0010aJ\u0010\u0010b\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\bb\u0010cJ\u0010\u0010d\u001a\u00020\u001eHÆ\u0003¢\u0006\u0004\bd\u0010eJ\u0010\u0010f\u001a\u00020 HÆ\u0003¢\u0006\u0004\bf\u0010gJ\u0010\u0010h\u001a\u00020\"HÆ\u0003¢\u0006\u0004\bh\u0010iJ\u0010\u0010j\u001a\u00020$HÆ\u0003¢\u0006\u0004\bj\u0010kJ\u0010\u0010l\u001a\u00020&HÆ\u0003¢\u0006\u0004\bl\u0010mJ\u0010\u0010n\u001a\u00020(HÆ\u0003¢\u0006\u0004\bn\u0010oJ\u0010\u0010p\u001a\u00020*HÆ\u0003¢\u0006\u0004\bp\u0010qJ\u0010\u0010r\u001a\u00020,HÆ\u0003¢\u0006\u0004\br\u0010sJ\u0010\u0010t\u001a\u00020.HÆ\u0003¢\u0006\u0004\bt\u0010uJ\u0010\u0010v\u001a\u000200HÆ\u0003¢\u0006\u0004\bv\u0010wJ\u0010\u0010x\u001a\u000202HÆ\u0003¢\u0006\u0004\bx\u0010yJ\u0010\u0010z\u001a\u000204HÆ\u0003¢\u0006\u0004\bz\u0010{J\u0010\u0010|\u001a\u000206HÆ\u0003¢\u0006\u0004\b|\u0010}J\u0010\u0010~\u001a\u000208HÆ\u0003¢\u0006\u0004\b~\u0010\u007fJ\u0013\u0010\u0080\u0001\u001a\u00020:HÆ\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0082\u0001\u001a\u00020<HÆ\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0013\u0010\u0084\u0001\u001a\u00020>HÆ\u0003¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0013\u0010\u0086\u0001\u001a\u00020@HÆ\u0003¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0088\u0001\u001a\u00020BHÆ\u0003¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0013\u0010\u008a\u0001\u001a\u00020DHÆ\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001Jç\u0002\u0010\u008c\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\b\b\u0002\u00105\u001a\u0002042\b\b\u0002\u00107\u001a\u0002062\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010;\u001a\u00020:2\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010A\u001a\u00020@2\b\b\u0002\u0010C\u001a\u00020B2\b\b\u0002\u0010E\u001a\u00020DHÆ\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0014\u0010\u008f\u0001\u001a\u00030\u008e\u0001HÖ\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0014\u0010\u0092\u0001\u001a\u00030\u0091\u0001HÖ\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001f\u0010\u0096\u0001\u001a\u00030\u0095\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010IR\u0019\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010KR\u0019\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010MR\u0019\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000e\n\u0005\b\t\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010OR\u0019\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b\u000b\u0010 \u0001\u001a\u0005\b¡\u0001\u0010QR\u0019\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000e\n\u0005\b\r\u0010¢\u0001\u001a\u0005\b£\u0001\u0010SR\u0019\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000e\n\u0005\b\u000f\u0010¤\u0001\u001a\u0005\b¥\u0001\u0010UR\u0019\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\u000e\n\u0005\b\u0011\u0010¦\u0001\u001a\u0005\b§\u0001\u0010WR\u0019\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\u000e\n\u0005\b\u0013\u0010¨\u0001\u001a\u0005\b©\u0001\u0010YR\u0019\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u000e\n\u0005\b\u0015\u0010ª\u0001\u001a\u0005\b«\u0001\u0010[R\u0019\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010¬\u0001\u001a\u0005\b\u00ad\u0001\u0010]R\u0019\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u000e\n\u0005\b\u0019\u0010®\u0001\u001a\u0005\b¯\u0001\u0010_R\u0019\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u000e\n\u0005\b\u001b\u0010°\u0001\u001a\u0005\b±\u0001\u0010aR\u0019\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010²\u0001\u001a\u0005\b³\u0001\u0010cR\u0019\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010´\u0001\u001a\u0005\bµ\u0001\u0010eR\u0019\u0010!\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b!\u0010¶\u0001\u001a\u0005\b·\u0001\u0010gR\u0019\u0010#\u001a\u00020\"8\u0006¢\u0006\u000e\n\u0005\b#\u0010¸\u0001\u001a\u0005\b¹\u0001\u0010iR\u0019\u0010%\u001a\u00020$8\u0006¢\u0006\u000e\n\u0005\b%\u0010º\u0001\u001a\u0005\b»\u0001\u0010kR\u0019\u0010'\u001a\u00020&8\u0006¢\u0006\u000e\n\u0005\b'\u0010¼\u0001\u001a\u0005\b½\u0001\u0010mR\u0019\u0010)\u001a\u00020(8\u0006¢\u0006\u000e\n\u0005\b)\u0010¾\u0001\u001a\u0005\b¿\u0001\u0010oR\u0019\u0010+\u001a\u00020*8\u0006¢\u0006\u000e\n\u0005\b+\u0010À\u0001\u001a\u0005\bÁ\u0001\u0010qR\u0019\u0010-\u001a\u00020,8\u0006¢\u0006\u000e\n\u0005\b-\u0010Â\u0001\u001a\u0005\bÃ\u0001\u0010sR\u0019\u0010/\u001a\u00020.8\u0006¢\u0006\u000e\n\u0005\b/\u0010Ä\u0001\u001a\u0005\bÅ\u0001\u0010uR\u0019\u00101\u001a\u0002008\u0006¢\u0006\u000e\n\u0005\b1\u0010Æ\u0001\u001a\u0005\bÇ\u0001\u0010wR\u0019\u00103\u001a\u0002028\u0006¢\u0006\u000e\n\u0005\b3\u0010È\u0001\u001a\u0005\bÉ\u0001\u0010yR\u0019\u00105\u001a\u0002048\u0006¢\u0006\u000e\n\u0005\b5\u0010Ê\u0001\u001a\u0005\bË\u0001\u0010{R\u0019\u00107\u001a\u0002068\u0006¢\u0006\u000e\n\u0005\b7\u0010Ì\u0001\u001a\u0005\bÍ\u0001\u0010}R\u0019\u00109\u001a\u0002088\u0006¢\u0006\u000e\n\u0005\b9\u0010Î\u0001\u001a\u0005\bÏ\u0001\u0010\u007fR\u001a\u0010;\u001a\u00020:8\u0006¢\u0006\u000f\n\u0005\b;\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010\u0081\u0001R\u001a\u0010=\u001a\u00020<8\u0006¢\u0006\u000f\n\u0005\b=\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010\u0083\u0001R\u001a\u0010?\u001a\u00020>8\u0006¢\u0006\u000f\n\u0005\b?\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010\u0085\u0001R\u001a\u0010A\u001a\u00020@8\u0006¢\u0006\u000f\n\u0005\bA\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010\u0087\u0001R\u001a\u0010C\u001a\u00020B8\u0006¢\u0006\u000f\n\u0005\bC\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010\u0089\u0001R\u001a\u0010E\u001a\u00020D8\u0006¢\u0006\u000f\n\u0005\bE\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010\u008b\u0001¨\u0006Ü\u0001"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "", "Lcom/oplus/aiunit/vision/xcl;", "stepGoal", "Lcom/oplus/aiunit/vision/gq2;", "calorieGoal", "Lcom/oplus/aiunit/vision/o77;", "exerciseTimeGoal", "Lcom/oplus/aiunit/vision/is;", "activityGoal", "Lcom/oplus/aiunit/vision/qvh;", "sedentary", "Lcom/oplus/aiunit/vision/os;", "activityNotification", "Lcom/oplus/aiunit/vision/qe7;", "fallDown", "Lcom/oplus/aiunit/vision/fw0;", "autoMeasureHeartRate", "Lcom/oplus/aiunit/vision/hkf;", "quietHeartRate", "Lcom/oplus/aiunit/vision/zyk;", "sportsHeartRate", "Lcom/oplus/aiunit/vision/s0;", "afib", "Lcom/oplus/aiunit/vision/thl;", "stressAutoMeasure", "Lcom/oplus/aiunit/vision/w12;", "breatheRelax", "Lcom/oplus/aiunit/vision/evj;", "spo2AllDayMonitor", "Lcom/oplus/aiunit/vision/uyp;", "wristTemperature", "Lcom/oplus/aiunit/vision/hrd;", "osa", "Lcom/oplus/aiunit/vision/hxj;", DBAssessmentRecord.SPO2, "Lcom/oplus/aiunit/vision/v12;", "breatheRate", "Lcom/oplus/aiunit/vision/l9j;", "sleepRem", "Lcom/oplus/aiunit/vision/hyk;", "sportsAutoPause", "Lcom/oplus/aiunit/vision/jyk;", "sportsAutoRecognize", "Lcom/oplus/aiunit/vision/h3l;", "sportsVoiceBroadcast", "Lcom/oplus/aiunit/vision/wh6;", "doubleClickVoiceBroadcast", "Lcom/oplus/aiunit/vision/x42;", "buttonToPauseOrResume", "Lcom/oplus/aiunit/vision/c74;", "continueSportRemindSettings", "Lcom/oplus/aiunit/vision/px6;", "endSportRemindSettings", "Lcom/oplus/aiunit/vision/flb;", "measureUnitSettings", "Lcom/oplus/aiunit/vision/ktb;", "meditationBreathSettings", "Lcom/oplus/aiunit/vision/jr;", "achievementReminderSettings", "Lcom/oplus/aiunit/vision/dxb;", "menstrualCycleSettings", "Lcom/oplus/aiunit/vision/msc;", "newGoalSettingSelected", "Lcom/oplus/aiunit/vision/ivl;", "sunshineDurationSettings", "Lcom/oplus/aiunit/vision/qrg;", "regularEarlyBedtimeSettings", "Lcom/oplus/aiunit/vision/v1k;", "sportCastQueryModeSettings", "<init>", "(Lcom/oplus/aiunit/vision/xcl;Lcom/oplus/aiunit/vision/gq2;Lcom/oplus/aiunit/vision/o77;Lcom/oplus/aiunit/vision/is;Lcom/oplus/aiunit/vision/qvh;Lcom/oplus/aiunit/vision/os;Lcom/oplus/aiunit/vision/qe7;Lcom/oplus/aiunit/vision/fw0;Lcom/oplus/aiunit/vision/hkf;Lcom/oplus/aiunit/vision/zyk;Lcom/oplus/aiunit/vision/s0;Lcom/oplus/aiunit/vision/thl;Lcom/oplus/aiunit/vision/w12;Lcom/oplus/aiunit/vision/evj;Lcom/oplus/aiunit/vision/uyp;Lcom/oplus/aiunit/vision/hrd;Lcom/oplus/aiunit/vision/hxj;Lcom/oplus/aiunit/vision/v12;Lcom/oplus/aiunit/vision/l9j;Lcom/oplus/aiunit/vision/hyk;Lcom/oplus/aiunit/vision/jyk;Lcom/oplus/aiunit/vision/h3l;Lcom/oplus/aiunit/vision/wh6;Lcom/oplus/aiunit/vision/x42;Lcom/oplus/aiunit/vision/c74;Lcom/oplus/aiunit/vision/px6;Lcom/oplus/aiunit/vision/flb;Lcom/oplus/aiunit/vision/ktb;Lcom/oplus/aiunit/vision/jr;Lcom/oplus/aiunit/vision/dxb;Lcom/oplus/aiunit/vision/msc;Lcom/oplus/aiunit/vision/ivl;Lcom/oplus/aiunit/vision/qrg;Lcom/oplus/aiunit/vision/v1k;)V", "component1", "()Lcom/oplus/aiunit/vision/xcl;", "component2", "()Lcom/oplus/aiunit/vision/gq2;", "component3", "()Lcom/oplus/aiunit/vision/o77;", "component4", "()Lcom/oplus/aiunit/vision/is;", "component5", "()Lcom/oplus/aiunit/vision/qvh;", "component6", "()Lcom/oplus/aiunit/vision/os;", "component7", "()Lcom/oplus/aiunit/vision/qe7;", "component8", "()Lcom/oplus/aiunit/vision/fw0;", "component9", "()Lcom/oplus/aiunit/vision/hkf;", "component10", "()Lcom/oplus/aiunit/vision/zyk;", "component11", "()Lcom/oplus/aiunit/vision/s0;", "component12", "()Lcom/oplus/aiunit/vision/thl;", "component13", "()Lcom/oplus/aiunit/vision/w12;", "component14", "()Lcom/oplus/aiunit/vision/evj;", "component15", "()Lcom/oplus/aiunit/vision/uyp;", "component16", "()Lcom/oplus/aiunit/vision/hrd;", "component17", "()Lcom/oplus/aiunit/vision/hxj;", "component18", "()Lcom/oplus/aiunit/vision/v12;", "component19", "()Lcom/oplus/aiunit/vision/l9j;", "component20", "()Lcom/oplus/aiunit/vision/hyk;", "component21", "()Lcom/oplus/aiunit/vision/jyk;", "component22", "()Lcom/oplus/aiunit/vision/h3l;", "component23", "()Lcom/oplus/aiunit/vision/wh6;", "component24", "()Lcom/oplus/aiunit/vision/x42;", "component25", "()Lcom/oplus/aiunit/vision/c74;", "component26", "()Lcom/oplus/aiunit/vision/px6;", "component27", "()Lcom/oplus/aiunit/vision/flb;", "component28", "()Lcom/oplus/aiunit/vision/ktb;", "component29", "()Lcom/oplus/aiunit/vision/jr;", "component30", "()Lcom/oplus/aiunit/vision/dxb;", "component31", "()Lcom/oplus/aiunit/vision/msc;", "component32", "()Lcom/oplus/aiunit/vision/ivl;", "component33", "()Lcom/oplus/aiunit/vision/qrg;", "component34", "()Lcom/oplus/aiunit/vision/v1k;", "copy", "(Lcom/oplus/aiunit/vision/xcl;Lcom/oplus/aiunit/vision/gq2;Lcom/oplus/aiunit/vision/o77;Lcom/oplus/aiunit/vision/is;Lcom/oplus/aiunit/vision/qvh;Lcom/oplus/aiunit/vision/os;Lcom/oplus/aiunit/vision/qe7;Lcom/oplus/aiunit/vision/fw0;Lcom/oplus/aiunit/vision/hkf;Lcom/oplus/aiunit/vision/zyk;Lcom/oplus/aiunit/vision/s0;Lcom/oplus/aiunit/vision/thl;Lcom/oplus/aiunit/vision/w12;Lcom/oplus/aiunit/vision/evj;Lcom/oplus/aiunit/vision/uyp;Lcom/oplus/aiunit/vision/hrd;Lcom/oplus/aiunit/vision/hxj;Lcom/oplus/aiunit/vision/v12;Lcom/oplus/aiunit/vision/l9j;Lcom/oplus/aiunit/vision/hyk;Lcom/oplus/aiunit/vision/jyk;Lcom/oplus/aiunit/vision/h3l;Lcom/oplus/aiunit/vision/wh6;Lcom/oplus/aiunit/vision/x42;Lcom/oplus/aiunit/vision/c74;Lcom/oplus/aiunit/vision/px6;Lcom/oplus/aiunit/vision/flb;Lcom/oplus/aiunit/vision/ktb;Lcom/oplus/aiunit/vision/jr;Lcom/oplus/aiunit/vision/dxb;Lcom/oplus/aiunit/vision/msc;Lcom/oplus/aiunit/vision/ivl;Lcom/oplus/aiunit/vision/qrg;Lcom/oplus/aiunit/vision/v1k;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/xcl;", "getStepGoal", "Lcom/oplus/aiunit/vision/gq2;", "getCalorieGoal", "Lcom/oplus/aiunit/vision/o77;", "getExerciseTimeGoal", "Lcom/oplus/aiunit/vision/is;", "getActivityGoal", "Lcom/oplus/aiunit/vision/qvh;", "getSedentary", "Lcom/oplus/aiunit/vision/os;", "getActivityNotification", "Lcom/oplus/aiunit/vision/qe7;", "getFallDown", "Lcom/oplus/aiunit/vision/fw0;", "getAutoMeasureHeartRate", "Lcom/oplus/aiunit/vision/hkf;", "getQuietHeartRate", "Lcom/oplus/aiunit/vision/zyk;", "getSportsHeartRate", "Lcom/oplus/aiunit/vision/s0;", "getAfib", "Lcom/oplus/aiunit/vision/thl;", "getStressAutoMeasure", "Lcom/oplus/aiunit/vision/w12;", "getBreatheRelax", "Lcom/oplus/aiunit/vision/evj;", "getSpo2AllDayMonitor", "Lcom/oplus/aiunit/vision/uyp;", "getWristTemperature", "Lcom/oplus/aiunit/vision/hrd;", "getOsa", "Lcom/oplus/aiunit/vision/hxj;", "getSpo2", "Lcom/oplus/aiunit/vision/v12;", "getBreatheRate", "Lcom/oplus/aiunit/vision/l9j;", "getSleepRem", "Lcom/oplus/aiunit/vision/hyk;", "getSportsAutoPause", "Lcom/oplus/aiunit/vision/jyk;", "getSportsAutoRecognize", "Lcom/oplus/aiunit/vision/h3l;", "getSportsVoiceBroadcast", "Lcom/oplus/aiunit/vision/wh6;", "getDoubleClickVoiceBroadcast", "Lcom/oplus/aiunit/vision/x42;", "getButtonToPauseOrResume", "Lcom/oplus/aiunit/vision/c74;", "getContinueSportRemindSettings", "Lcom/oplus/aiunit/vision/px6;", "getEndSportRemindSettings", "Lcom/oplus/aiunit/vision/flb;", "getMeasureUnitSettings", "Lcom/oplus/aiunit/vision/ktb;", "getMeditationBreathSettings", "Lcom/oplus/aiunit/vision/jr;", "getAchievementReminderSettings", "Lcom/oplus/aiunit/vision/dxb;", "getMenstrualCycleSettings", "Lcom/oplus/aiunit/vision/msc;", "getNewGoalSettingSelected", "Lcom/oplus/aiunit/vision/ivl;", "getSunshineDurationSettings", "Lcom/oplus/aiunit/vision/qrg;", "getRegularEarlyBedtimeSettings", "Lcom/oplus/aiunit/vision/v1k;", "getSportCastQueryModeSettings", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class DeviceSettings {
    public static final int $stable = 8;

    @NotNull
    private final jr achievementReminderSettings;

    @NotNull
    private final is activityGoal;

    @NotNull
    private final os activityNotification;

    @NotNull
    private final s0 afib;

    @NotNull
    private final fw0 autoMeasureHeartRate;

    @NotNull
    private final v12 breatheRate;

    @NotNull
    private final w12 breatheRelax;

    @NotNull
    private final x42 buttonToPauseOrResume;

    @NotNull
    private final gq2 calorieGoal;

    @NotNull
    private final c74 continueSportRemindSettings;

    @NotNull
    private final wh6 doubleClickVoiceBroadcast;

    @NotNull
    private final px6 endSportRemindSettings;

    @NotNull
    private final o77 exerciseTimeGoal;

    @NotNull
    private final qe7 fallDown;

    @NotNull
    private final flb measureUnitSettings;

    @NotNull
    private final ktb meditationBreathSettings;

    @NotNull
    private final dxb menstrualCycleSettings;

    @NotNull
    private final msc newGoalSettingSelected;

    @NotNull
    private final hrd osa;

    @NotNull
    private final hkf quietHeartRate;

    @NotNull
    private final qrg regularEarlyBedtimeSettings;

    @NotNull
    private final qvh sedentary;

    @NotNull
    private final l9j sleepRem;

    @NotNull
    private final hxj spo2;

    @NotNull
    private final evj spo2AllDayMonitor;

    @NotNull
    private final v1k sportCastQueryModeSettings;

    @NotNull
    private final hyk sportsAutoPause;

    @NotNull
    private final jyk sportsAutoRecognize;

    @NotNull
    private final zyk sportsHeartRate;

    @NotNull
    private final h3l sportsVoiceBroadcast;

    @NotNull
    private final xcl stepGoal;

    @NotNull
    private final thl stressAutoMeasure;

    @NotNull
    private final ivl sunshineDurationSettings;

    @NotNull
    private final uyp wristTemperature;

    public DeviceSettings() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 3, null);
    }

    public static /* synthetic */ DeviceSettings copy$default(DeviceSettings deviceSettings, xcl xclVar, gq2 gq2Var, o77 o77Var, is isVar, qvh qvhVar, os osVar, qe7 qe7Var, fw0 fw0Var, hkf hkfVar, zyk zykVar, s0 s0Var, thl thlVar, w12 w12Var, evj evjVar, uyp uypVar, hrd hrdVar, hxj hxjVar, v12 v12Var, l9j l9jVar, hyk hykVar, jyk jykVar, h3l h3lVar, wh6 wh6Var, x42 x42Var, c74 c74Var, px6 px6Var, flb flbVar, ktb ktbVar, jr jrVar, dxb dxbVar, msc mscVar, ivl ivlVar, qrg qrgVar, v1k v1kVar, int i, int i2, Object obj) {
        v1k v1kVar2;
        qrg qrgVar2;
        v12 v12Var2;
        l9j l9jVar2;
        hyk hykVar2;
        jyk jykVar2;
        h3l h3lVar2;
        wh6 wh6Var2;
        x42 x42Var2;
        c74 c74Var2;
        px6 px6Var2;
        flb flbVar2;
        ktb ktbVar2;
        jr jrVar2;
        dxb dxbVar2;
        msc mscVar2;
        ivl ivlVar2;
        uyp uypVar2;
        o77 o77Var2;
        is isVar2;
        qvh qvhVar2;
        os osVar2;
        qe7 qe7Var2;
        fw0 fw0Var2;
        hkf hkfVar2;
        zyk zykVar2;
        s0 s0Var2;
        thl thlVar2;
        w12 w12Var2;
        evj evjVar2;
        hrd hrdVar2;
        hxj hxjVar2;
        gq2 gq2Var2;
        xcl xclVar2 = (i & 1) != 0 ? deviceSettings.stepGoal : xclVar;
        gq2 gq2Var3 = (i & 2) != 0 ? deviceSettings.calorieGoal : gq2Var;
        o77 o77Var3 = (i & 4) != 0 ? deviceSettings.exerciseTimeGoal : o77Var;
        is isVar3 = (i & 8) != 0 ? deviceSettings.activityGoal : isVar;
        qvh qvhVar3 = (i & 16) != 0 ? deviceSettings.sedentary : qvhVar;
        os osVar3 = (i & 32) != 0 ? deviceSettings.activityNotification : osVar;
        qe7 qe7Var3 = (i & 64) != 0 ? deviceSettings.fallDown : qe7Var;
        fw0 fw0Var3 = (i & 128) != 0 ? deviceSettings.autoMeasureHeartRate : fw0Var;
        hkf hkfVar3 = (i & 256) != 0 ? deviceSettings.quietHeartRate : hkfVar;
        zyk zykVar3 = (i & 512) != 0 ? deviceSettings.sportsHeartRate : zykVar;
        s0 s0Var3 = (i & 1024) != 0 ? deviceSettings.afib : s0Var;
        thl thlVar3 = (i & 2048) != 0 ? deviceSettings.stressAutoMeasure : thlVar;
        w12 w12Var3 = (i & 4096) != 0 ? deviceSettings.breatheRelax : w12Var;
        evj evjVar3 = (i & 8192) != 0 ? deviceSettings.spo2AllDayMonitor : evjVar;
        xcl xclVar3 = xclVar2;
        uyp uypVar3 = (i & 16384) != 0 ? deviceSettings.wristTemperature : uypVar;
        hrd hrdVar3 = (i & 32768) != 0 ? deviceSettings.osa : hrdVar;
        hxj hxjVar3 = (i & 65536) != 0 ? deviceSettings.spo2 : hxjVar;
        v12 v12Var3 = (i & 131072) != 0 ? deviceSettings.breatheRate : v12Var;
        l9j l9jVar3 = (i & 262144) != 0 ? deviceSettings.sleepRem : l9jVar;
        hyk hykVar3 = (i & 524288) != 0 ? deviceSettings.sportsAutoPause : hykVar;
        jyk jykVar3 = (i & 1048576) != 0 ? deviceSettings.sportsAutoRecognize : jykVar;
        h3l h3lVar3 = (i & 2097152) != 0 ? deviceSettings.sportsVoiceBroadcast : h3lVar;
        wh6 wh6Var3 = (i & 4194304) != 0 ? deviceSettings.doubleClickVoiceBroadcast : wh6Var;
        x42 x42Var3 = (i & 8388608) != 0 ? deviceSettings.buttonToPauseOrResume : x42Var;
        c74 c74Var3 = (i & 16777216) != 0 ? deviceSettings.continueSportRemindSettings : c74Var;
        px6 px6Var3 = (i & 33554432) != 0 ? deviceSettings.endSportRemindSettings : px6Var;
        flb flbVar3 = (i & 67108864) != 0 ? deviceSettings.measureUnitSettings : flbVar;
        ktb ktbVar3 = (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? deviceSettings.meditationBreathSettings : ktbVar;
        jr jrVar3 = (i & 268435456) != 0 ? deviceSettings.achievementReminderSettings : jrVar;
        dxb dxbVar3 = (i & 536870912) != 0 ? deviceSettings.menstrualCycleSettings : dxbVar;
        msc mscVar3 = (i & 1073741824) != 0 ? deviceSettings.newGoalSettingSelected : mscVar;
        ivl ivlVar3 = (i & Integer.MIN_VALUE) != 0 ? deviceSettings.sunshineDurationSettings : ivlVar;
        qrg qrgVar3 = (i2 & 1) != 0 ? deviceSettings.regularEarlyBedtimeSettings : qrgVar;
        if ((i2 & 2) != 0) {
            qrgVar2 = qrgVar3;
            v1kVar2 = deviceSettings.sportCastQueryModeSettings;
            l9jVar2 = l9jVar3;
            hykVar2 = hykVar3;
            jykVar2 = jykVar3;
            h3lVar2 = h3lVar3;
            wh6Var2 = wh6Var3;
            x42Var2 = x42Var3;
            c74Var2 = c74Var3;
            px6Var2 = px6Var3;
            flbVar2 = flbVar3;
            ktbVar2 = ktbVar3;
            jrVar2 = jrVar3;
            dxbVar2 = dxbVar3;
            mscVar2 = mscVar3;
            ivlVar2 = ivlVar3;
            uypVar2 = uypVar3;
            isVar2 = isVar3;
            qvhVar2 = qvhVar3;
            osVar2 = osVar3;
            qe7Var2 = qe7Var3;
            fw0Var2 = fw0Var3;
            hkfVar2 = hkfVar3;
            zykVar2 = zykVar3;
            s0Var2 = s0Var3;
            thlVar2 = thlVar3;
            w12Var2 = w12Var3;
            evjVar2 = evjVar3;
            hrdVar2 = hrdVar3;
            hxjVar2 = hxjVar3;
            v12Var2 = v12Var3;
            gq2Var2 = gq2Var3;
            o77Var2 = o77Var3;
        } else {
            v1kVar2 = v1kVar;
            qrgVar2 = qrgVar3;
            v12Var2 = v12Var3;
            l9jVar2 = l9jVar3;
            hykVar2 = hykVar3;
            jykVar2 = jykVar3;
            h3lVar2 = h3lVar3;
            wh6Var2 = wh6Var3;
            x42Var2 = x42Var3;
            c74Var2 = c74Var3;
            px6Var2 = px6Var3;
            flbVar2 = flbVar3;
            ktbVar2 = ktbVar3;
            jrVar2 = jrVar3;
            dxbVar2 = dxbVar3;
            mscVar2 = mscVar3;
            ivlVar2 = ivlVar3;
            uypVar2 = uypVar3;
            o77Var2 = o77Var3;
            isVar2 = isVar3;
            qvhVar2 = qvhVar3;
            osVar2 = osVar3;
            qe7Var2 = qe7Var3;
            fw0Var2 = fw0Var3;
            hkfVar2 = hkfVar3;
            zykVar2 = zykVar3;
            s0Var2 = s0Var3;
            thlVar2 = thlVar3;
            w12Var2 = w12Var3;
            evjVar2 = evjVar3;
            hrdVar2 = hrdVar3;
            hxjVar2 = hxjVar3;
            gq2Var2 = gq2Var3;
        }
        return deviceSettings.copy(xclVar3, gq2Var2, o77Var2, isVar2, qvhVar2, osVar2, qe7Var2, fw0Var2, hkfVar2, zykVar2, s0Var2, thlVar2, w12Var2, evjVar2, uypVar2, hrdVar2, hxjVar2, v12Var2, l9jVar2, hykVar2, jykVar2, h3lVar2, wh6Var2, x42Var2, c74Var2, px6Var2, flbVar2, ktbVar2, jrVar2, dxbVar2, mscVar2, ivlVar2, qrgVar2, v1kVar2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final xcl getStepGoal() {
        return this.stepGoal;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final zyk getSportsHeartRate() {
        return this.sportsHeartRate;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final s0 getAfib() {
        return this.afib;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final thl getStressAutoMeasure() {
        return this.stressAutoMeasure;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final w12 getBreatheRelax() {
        return this.breatheRelax;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final evj getSpo2AllDayMonitor() {
        return this.spo2AllDayMonitor;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final uyp getWristTemperature() {
        return this.wristTemperature;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final hrd getOsa() {
        return this.osa;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final hxj getSpo2() {
        return this.spo2;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final v12 getBreatheRate() {
        return this.breatheRate;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final l9j getSleepRem() {
        return this.sleepRem;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final gq2 getCalorieGoal() {
        return this.calorieGoal;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final hyk getSportsAutoPause() {
        return this.sportsAutoPause;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final jyk getSportsAutoRecognize() {
        return this.sportsAutoRecognize;
    }

    @NotNull
    /* renamed from: component22, reason: from getter */
    public final h3l getSportsVoiceBroadcast() {
        return this.sportsVoiceBroadcast;
    }

    @NotNull
    /* renamed from: component23, reason: from getter */
    public final wh6 getDoubleClickVoiceBroadcast() {
        return this.doubleClickVoiceBroadcast;
    }

    @NotNull
    /* renamed from: component24, reason: from getter */
    public final x42 getButtonToPauseOrResume() {
        return this.buttonToPauseOrResume;
    }

    @NotNull
    /* renamed from: component25, reason: from getter */
    public final c74 getContinueSportRemindSettings() {
        return this.continueSportRemindSettings;
    }

    @NotNull
    /* renamed from: component26, reason: from getter */
    public final px6 getEndSportRemindSettings() {
        return this.endSportRemindSettings;
    }

    @NotNull
    /* renamed from: component27, reason: from getter */
    public final flb getMeasureUnitSettings() {
        return this.measureUnitSettings;
    }

    @NotNull
    /* renamed from: component28, reason: from getter */
    public final ktb getMeditationBreathSettings() {
        return this.meditationBreathSettings;
    }

    @NotNull
    /* renamed from: component29, reason: from getter */
    public final jr getAchievementReminderSettings() {
        return this.achievementReminderSettings;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final o77 getExerciseTimeGoal() {
        return this.exerciseTimeGoal;
    }

    @NotNull
    /* renamed from: component30, reason: from getter */
    public final dxb getMenstrualCycleSettings() {
        return this.menstrualCycleSettings;
    }

    @NotNull
    /* renamed from: component31, reason: from getter */
    public final msc getNewGoalSettingSelected() {
        return this.newGoalSettingSelected;
    }

    @NotNull
    /* renamed from: component32, reason: from getter */
    public final ivl getSunshineDurationSettings() {
        return this.sunshineDurationSettings;
    }

    @NotNull
    /* renamed from: component33, reason: from getter */
    public final qrg getRegularEarlyBedtimeSettings() {
        return this.regularEarlyBedtimeSettings;
    }

    @NotNull
    /* renamed from: component34, reason: from getter */
    public final v1k getSportCastQueryModeSettings() {
        return this.sportCastQueryModeSettings;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final is getActivityGoal() {
        return this.activityGoal;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final qvh getSedentary() {
        return this.sedentary;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final os getActivityNotification() {
        return this.activityNotification;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final qe7 getFallDown() {
        return this.fallDown;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final fw0 getAutoMeasureHeartRate() {
        return this.autoMeasureHeartRate;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final hkf getQuietHeartRate() {
        return this.quietHeartRate;
    }

    @NotNull
    public final DeviceSettings copy(@NotNull xcl stepGoal, @NotNull gq2 calorieGoal, @NotNull o77 exerciseTimeGoal, @NotNull is activityGoal, @NotNull qvh sedentary, @NotNull os activityNotification, @NotNull qe7 fallDown, @NotNull fw0 autoMeasureHeartRate, @NotNull hkf quietHeartRate, @NotNull zyk sportsHeartRate, @NotNull s0 afib, @NotNull thl stressAutoMeasure, @NotNull w12 breatheRelax, @NotNull evj spo2AllDayMonitor, @NotNull uyp wristTemperature, @NotNull hrd osa, @NotNull hxj spo2, @NotNull v12 breatheRate, @NotNull l9j sleepRem, @NotNull hyk sportsAutoPause, @NotNull jyk sportsAutoRecognize, @NotNull h3l sportsVoiceBroadcast, @NotNull wh6 doubleClickVoiceBroadcast, @NotNull x42 buttonToPauseOrResume, @NotNull c74 continueSportRemindSettings, @NotNull px6 endSportRemindSettings, @NotNull flb measureUnitSettings, @NotNull ktb meditationBreathSettings, @NotNull jr achievementReminderSettings, @NotNull dxb menstrualCycleSettings, @NotNull msc newGoalSettingSelected, @NotNull ivl sunshineDurationSettings, @NotNull qrg regularEarlyBedtimeSettings, @NotNull v1k sportCastQueryModeSettings) {
        Intrinsics.checkNotNullParameter(stepGoal, "stepGoal");
        Intrinsics.checkNotNullParameter(calorieGoal, "calorieGoal");
        Intrinsics.checkNotNullParameter(exerciseTimeGoal, "exerciseTimeGoal");
        Intrinsics.checkNotNullParameter(activityGoal, "activityGoal");
        Intrinsics.checkNotNullParameter(sedentary, "sedentary");
        Intrinsics.checkNotNullParameter(activityNotification, "activityNotification");
        Intrinsics.checkNotNullParameter(fallDown, "fallDown");
        Intrinsics.checkNotNullParameter(autoMeasureHeartRate, "autoMeasureHeartRate");
        Intrinsics.checkNotNullParameter(quietHeartRate, "quietHeartRate");
        Intrinsics.checkNotNullParameter(sportsHeartRate, "sportsHeartRate");
        Intrinsics.checkNotNullParameter(afib, "afib");
        Intrinsics.checkNotNullParameter(stressAutoMeasure, "stressAutoMeasure");
        Intrinsics.checkNotNullParameter(breatheRelax, "breatheRelax");
        Intrinsics.checkNotNullParameter(spo2AllDayMonitor, "spo2AllDayMonitor");
        Intrinsics.checkNotNullParameter(wristTemperature, "wristTemperature");
        Intrinsics.checkNotNullParameter(osa, "osa");
        Intrinsics.checkNotNullParameter(spo2, "spo2");
        Intrinsics.checkNotNullParameter(breatheRate, "breatheRate");
        Intrinsics.checkNotNullParameter(sleepRem, "sleepRem");
        Intrinsics.checkNotNullParameter(sportsAutoPause, "sportsAutoPause");
        Intrinsics.checkNotNullParameter(sportsAutoRecognize, "sportsAutoRecognize");
        Intrinsics.checkNotNullParameter(sportsVoiceBroadcast, "sportsVoiceBroadcast");
        Intrinsics.checkNotNullParameter(doubleClickVoiceBroadcast, "doubleClickVoiceBroadcast");
        Intrinsics.checkNotNullParameter(buttonToPauseOrResume, "buttonToPauseOrResume");
        Intrinsics.checkNotNullParameter(continueSportRemindSettings, "continueSportRemindSettings");
        Intrinsics.checkNotNullParameter(endSportRemindSettings, "endSportRemindSettings");
        Intrinsics.checkNotNullParameter(measureUnitSettings, "measureUnitSettings");
        Intrinsics.checkNotNullParameter(meditationBreathSettings, "meditationBreathSettings");
        Intrinsics.checkNotNullParameter(achievementReminderSettings, "achievementReminderSettings");
        Intrinsics.checkNotNullParameter(menstrualCycleSettings, "menstrualCycleSettings");
        Intrinsics.checkNotNullParameter(newGoalSettingSelected, "newGoalSettingSelected");
        Intrinsics.checkNotNullParameter(sunshineDurationSettings, "sunshineDurationSettings");
        Intrinsics.checkNotNullParameter(regularEarlyBedtimeSettings, "regularEarlyBedtimeSettings");
        Intrinsics.checkNotNullParameter(sportCastQueryModeSettings, "sportCastQueryModeSettings");
        return new DeviceSettings(stepGoal, calorieGoal, exerciseTimeGoal, activityGoal, sedentary, activityNotification, fallDown, autoMeasureHeartRate, quietHeartRate, sportsHeartRate, afib, stressAutoMeasure, breatheRelax, spo2AllDayMonitor, wristTemperature, osa, spo2, breatheRate, sleepRem, sportsAutoPause, sportsAutoRecognize, sportsVoiceBroadcast, doubleClickVoiceBroadcast, buttonToPauseOrResume, continueSportRemindSettings, endSportRemindSettings, measureUnitSettings, meditationBreathSettings, achievementReminderSettings, menstrualCycleSettings, newGoalSettingSelected, sunshineDurationSettings, regularEarlyBedtimeSettings, sportCastQueryModeSettings);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceSettings)) {
            return false;
        }
        DeviceSettings deviceSettings = (DeviceSettings) other;
        return Intrinsics.areEqual(this.stepGoal, deviceSettings.stepGoal) && Intrinsics.areEqual(this.calorieGoal, deviceSettings.calorieGoal) && Intrinsics.areEqual(this.exerciseTimeGoal, deviceSettings.exerciseTimeGoal) && Intrinsics.areEqual(this.activityGoal, deviceSettings.activityGoal) && Intrinsics.areEqual(this.sedentary, deviceSettings.sedentary) && Intrinsics.areEqual(this.activityNotification, deviceSettings.activityNotification) && Intrinsics.areEqual(this.fallDown, deviceSettings.fallDown) && Intrinsics.areEqual(this.autoMeasureHeartRate, deviceSettings.autoMeasureHeartRate) && Intrinsics.areEqual(this.quietHeartRate, deviceSettings.quietHeartRate) && Intrinsics.areEqual(this.sportsHeartRate, deviceSettings.sportsHeartRate) && Intrinsics.areEqual(this.afib, deviceSettings.afib) && Intrinsics.areEqual(this.stressAutoMeasure, deviceSettings.stressAutoMeasure) && Intrinsics.areEqual(this.breatheRelax, deviceSettings.breatheRelax) && Intrinsics.areEqual(this.spo2AllDayMonitor, deviceSettings.spo2AllDayMonitor) && Intrinsics.areEqual(this.wristTemperature, deviceSettings.wristTemperature) && Intrinsics.areEqual(this.osa, deviceSettings.osa) && Intrinsics.areEqual(this.spo2, deviceSettings.spo2) && Intrinsics.areEqual(this.breatheRate, deviceSettings.breatheRate) && Intrinsics.areEqual(this.sleepRem, deviceSettings.sleepRem) && Intrinsics.areEqual(this.sportsAutoPause, deviceSettings.sportsAutoPause) && Intrinsics.areEqual(this.sportsAutoRecognize, deviceSettings.sportsAutoRecognize) && Intrinsics.areEqual(this.sportsVoiceBroadcast, deviceSettings.sportsVoiceBroadcast) && Intrinsics.areEqual(this.doubleClickVoiceBroadcast, deviceSettings.doubleClickVoiceBroadcast) && Intrinsics.areEqual(this.buttonToPauseOrResume, deviceSettings.buttonToPauseOrResume) && Intrinsics.areEqual(this.continueSportRemindSettings, deviceSettings.continueSportRemindSettings) && Intrinsics.areEqual(this.endSportRemindSettings, deviceSettings.endSportRemindSettings) && Intrinsics.areEqual(this.measureUnitSettings, deviceSettings.measureUnitSettings) && Intrinsics.areEqual(this.meditationBreathSettings, deviceSettings.meditationBreathSettings) && Intrinsics.areEqual(this.achievementReminderSettings, deviceSettings.achievementReminderSettings) && Intrinsics.areEqual(this.menstrualCycleSettings, deviceSettings.menstrualCycleSettings) && Intrinsics.areEqual(this.newGoalSettingSelected, deviceSettings.newGoalSettingSelected) && Intrinsics.areEqual(this.sunshineDurationSettings, deviceSettings.sunshineDurationSettings) && Intrinsics.areEqual(this.regularEarlyBedtimeSettings, deviceSettings.regularEarlyBedtimeSettings) && Intrinsics.areEqual(this.sportCastQueryModeSettings, deviceSettings.sportCastQueryModeSettings);
    }

    @NotNull
    public final jr getAchievementReminderSettings() {
        return this.achievementReminderSettings;
    }

    @NotNull
    public final is getActivityGoal() {
        return this.activityGoal;
    }

    @NotNull
    public final os getActivityNotification() {
        return this.activityNotification;
    }

    @NotNull
    public final s0 getAfib() {
        return this.afib;
    }

    @NotNull
    public final fw0 getAutoMeasureHeartRate() {
        return this.autoMeasureHeartRate;
    }

    @NotNull
    public final v12 getBreatheRate() {
        return this.breatheRate;
    }

    @NotNull
    public final w12 getBreatheRelax() {
        return this.breatheRelax;
    }

    @NotNull
    public final x42 getButtonToPauseOrResume() {
        return this.buttonToPauseOrResume;
    }

    @NotNull
    public final gq2 getCalorieGoal() {
        return this.calorieGoal;
    }

    @NotNull
    public final c74 getContinueSportRemindSettings() {
        return this.continueSportRemindSettings;
    }

    @NotNull
    public final wh6 getDoubleClickVoiceBroadcast() {
        return this.doubleClickVoiceBroadcast;
    }

    @NotNull
    public final px6 getEndSportRemindSettings() {
        return this.endSportRemindSettings;
    }

    @NotNull
    public final o77 getExerciseTimeGoal() {
        return this.exerciseTimeGoal;
    }

    @NotNull
    public final qe7 getFallDown() {
        return this.fallDown;
    }

    @NotNull
    public final flb getMeasureUnitSettings() {
        return this.measureUnitSettings;
    }

    @NotNull
    public final ktb getMeditationBreathSettings() {
        return this.meditationBreathSettings;
    }

    @NotNull
    public final dxb getMenstrualCycleSettings() {
        return this.menstrualCycleSettings;
    }

    @NotNull
    public final msc getNewGoalSettingSelected() {
        return this.newGoalSettingSelected;
    }

    @NotNull
    public final hrd getOsa() {
        return this.osa;
    }

    @NotNull
    public final hkf getQuietHeartRate() {
        return this.quietHeartRate;
    }

    @NotNull
    public final qrg getRegularEarlyBedtimeSettings() {
        return this.regularEarlyBedtimeSettings;
    }

    @NotNull
    public final qvh getSedentary() {
        return this.sedentary;
    }

    @NotNull
    public final l9j getSleepRem() {
        return this.sleepRem;
    }

    @NotNull
    public final hxj getSpo2() {
        return this.spo2;
    }

    @NotNull
    public final evj getSpo2AllDayMonitor() {
        return this.spo2AllDayMonitor;
    }

    @NotNull
    public final v1k getSportCastQueryModeSettings() {
        return this.sportCastQueryModeSettings;
    }

    @NotNull
    public final hyk getSportsAutoPause() {
        return this.sportsAutoPause;
    }

    @NotNull
    public final jyk getSportsAutoRecognize() {
        return this.sportsAutoRecognize;
    }

    @NotNull
    public final zyk getSportsHeartRate() {
        return this.sportsHeartRate;
    }

    @NotNull
    public final h3l getSportsVoiceBroadcast() {
        return this.sportsVoiceBroadcast;
    }

    @NotNull
    public final xcl getStepGoal() {
        return this.stepGoal;
    }

    @NotNull
    public final thl getStressAutoMeasure() {
        return this.stressAutoMeasure;
    }

    @NotNull
    public final ivl getSunshineDurationSettings() {
        return this.sunshineDurationSettings;
    }

    @NotNull
    public final uyp getWristTemperature() {
        return this.wristTemperature;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.stepGoal.hashCode() * 31) + this.calorieGoal.hashCode()) * 31) + this.exerciseTimeGoal.hashCode()) * 31) + this.activityGoal.hashCode()) * 31) + this.sedentary.hashCode()) * 31) + this.activityNotification.hashCode()) * 31) + this.fallDown.hashCode()) * 31) + this.autoMeasureHeartRate.hashCode()) * 31) + this.quietHeartRate.hashCode()) * 31) + this.sportsHeartRate.hashCode()) * 31) + this.afib.hashCode()) * 31) + this.stressAutoMeasure.hashCode()) * 31) + this.breatheRelax.hashCode()) * 31) + this.spo2AllDayMonitor.hashCode()) * 31) + this.wristTemperature.hashCode()) * 31) + this.osa.hashCode()) * 31) + this.spo2.hashCode()) * 31) + this.breatheRate.hashCode()) * 31) + this.sleepRem.hashCode()) * 31) + this.sportsAutoPause.hashCode()) * 31) + this.sportsAutoRecognize.hashCode()) * 31) + this.sportsVoiceBroadcast.hashCode()) * 31) + this.doubleClickVoiceBroadcast.hashCode()) * 31) + this.buttonToPauseOrResume.hashCode()) * 31) + this.continueSportRemindSettings.hashCode()) * 31) + this.endSportRemindSettings.hashCode()) * 31) + this.measureUnitSettings.hashCode()) * 31) + this.meditationBreathSettings.hashCode()) * 31) + this.achievementReminderSettings.hashCode()) * 31) + this.menstrualCycleSettings.hashCode()) * 31) + this.newGoalSettingSelected.hashCode()) * 31) + this.sunshineDurationSettings.hashCode()) * 31) + this.regularEarlyBedtimeSettings.hashCode()) * 31) + this.sportCastQueryModeSettings.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceSettings(stepGoal=" + this.stepGoal + ", calorieGoal=" + this.calorieGoal + ", exerciseTimeGoal=" + this.exerciseTimeGoal + ", activityGoal=" + this.activityGoal + ", sedentary=" + this.sedentary + ", activityNotification=" + this.activityNotification + ", fallDown=" + this.fallDown + ", autoMeasureHeartRate=" + this.autoMeasureHeartRate + ", quietHeartRate=" + this.quietHeartRate + ", sportsHeartRate=" + this.sportsHeartRate + ", afib=" + this.afib + ", stressAutoMeasure=" + this.stressAutoMeasure + ", breatheRelax=" + this.breatheRelax + ", spo2AllDayMonitor=" + this.spo2AllDayMonitor + ", wristTemperature=" + this.wristTemperature + ", osa=" + this.osa + ", spo2=" + this.spo2 + ", breatheRate=" + this.breatheRate + ", sleepRem=" + this.sleepRem + ", sportsAutoPause=" + this.sportsAutoPause + ", sportsAutoRecognize=" + this.sportsAutoRecognize + ", sportsVoiceBroadcast=" + this.sportsVoiceBroadcast + ", doubleClickVoiceBroadcast=" + this.doubleClickVoiceBroadcast + ", buttonToPauseOrResume=" + this.buttonToPauseOrResume + ", continueSportRemindSettings=" + this.continueSportRemindSettings + ", endSportRemindSettings=" + this.endSportRemindSettings + ", measureUnitSettings=" + this.measureUnitSettings + ", meditationBreathSettings=" + this.meditationBreathSettings + ", achievementReminderSettings=" + this.achievementReminderSettings + ", menstrualCycleSettings=" + this.menstrualCycleSettings + ", newGoalSettingSelected=" + this.newGoalSettingSelected + ", sunshineDurationSettings=" + this.sunshineDurationSettings + ", regularEarlyBedtimeSettings=" + this.regularEarlyBedtimeSettings + ", sportCastQueryModeSettings=" + this.sportCastQueryModeSettings + ")";
    }

    public DeviceSettings(@NotNull xcl stepGoal, @NotNull gq2 calorieGoal, @NotNull o77 exerciseTimeGoal, @NotNull is activityGoal, @NotNull qvh sedentary, @NotNull os activityNotification, @NotNull qe7 fallDown, @NotNull fw0 autoMeasureHeartRate, @NotNull hkf quietHeartRate, @NotNull zyk sportsHeartRate, @NotNull s0 afib, @NotNull thl stressAutoMeasure, @NotNull w12 breatheRelax, @NotNull evj spo2AllDayMonitor, @NotNull uyp wristTemperature, @NotNull hrd osa, @NotNull hxj spo2, @NotNull v12 breatheRate, @NotNull l9j sleepRem, @NotNull hyk sportsAutoPause, @NotNull jyk sportsAutoRecognize, @NotNull h3l sportsVoiceBroadcast, @NotNull wh6 doubleClickVoiceBroadcast, @NotNull x42 buttonToPauseOrResume, @NotNull c74 continueSportRemindSettings, @NotNull px6 endSportRemindSettings, @NotNull flb measureUnitSettings, @NotNull ktb meditationBreathSettings, @NotNull jr achievementReminderSettings, @NotNull dxb menstrualCycleSettings, @NotNull msc newGoalSettingSelected, @NotNull ivl sunshineDurationSettings, @NotNull qrg regularEarlyBedtimeSettings, @NotNull v1k sportCastQueryModeSettings) {
        Intrinsics.checkNotNullParameter(stepGoal, "stepGoal");
        Intrinsics.checkNotNullParameter(calorieGoal, "calorieGoal");
        Intrinsics.checkNotNullParameter(exerciseTimeGoal, "exerciseTimeGoal");
        Intrinsics.checkNotNullParameter(activityGoal, "activityGoal");
        Intrinsics.checkNotNullParameter(sedentary, "sedentary");
        Intrinsics.checkNotNullParameter(activityNotification, "activityNotification");
        Intrinsics.checkNotNullParameter(fallDown, "fallDown");
        Intrinsics.checkNotNullParameter(autoMeasureHeartRate, "autoMeasureHeartRate");
        Intrinsics.checkNotNullParameter(quietHeartRate, "quietHeartRate");
        Intrinsics.checkNotNullParameter(sportsHeartRate, "sportsHeartRate");
        Intrinsics.checkNotNullParameter(afib, "afib");
        Intrinsics.checkNotNullParameter(stressAutoMeasure, "stressAutoMeasure");
        Intrinsics.checkNotNullParameter(breatheRelax, "breatheRelax");
        Intrinsics.checkNotNullParameter(spo2AllDayMonitor, "spo2AllDayMonitor");
        Intrinsics.checkNotNullParameter(wristTemperature, "wristTemperature");
        Intrinsics.checkNotNullParameter(osa, "osa");
        Intrinsics.checkNotNullParameter(spo2, "spo2");
        Intrinsics.checkNotNullParameter(breatheRate, "breatheRate");
        Intrinsics.checkNotNullParameter(sleepRem, "sleepRem");
        Intrinsics.checkNotNullParameter(sportsAutoPause, "sportsAutoPause");
        Intrinsics.checkNotNullParameter(sportsAutoRecognize, "sportsAutoRecognize");
        Intrinsics.checkNotNullParameter(sportsVoiceBroadcast, "sportsVoiceBroadcast");
        Intrinsics.checkNotNullParameter(doubleClickVoiceBroadcast, "doubleClickVoiceBroadcast");
        Intrinsics.checkNotNullParameter(buttonToPauseOrResume, "buttonToPauseOrResume");
        Intrinsics.checkNotNullParameter(continueSportRemindSettings, "continueSportRemindSettings");
        Intrinsics.checkNotNullParameter(endSportRemindSettings, "endSportRemindSettings");
        Intrinsics.checkNotNullParameter(measureUnitSettings, "measureUnitSettings");
        Intrinsics.checkNotNullParameter(meditationBreathSettings, "meditationBreathSettings");
        Intrinsics.checkNotNullParameter(achievementReminderSettings, "achievementReminderSettings");
        Intrinsics.checkNotNullParameter(menstrualCycleSettings, "menstrualCycleSettings");
        Intrinsics.checkNotNullParameter(newGoalSettingSelected, "newGoalSettingSelected");
        Intrinsics.checkNotNullParameter(sunshineDurationSettings, "sunshineDurationSettings");
        Intrinsics.checkNotNullParameter(regularEarlyBedtimeSettings, "regularEarlyBedtimeSettings");
        Intrinsics.checkNotNullParameter(sportCastQueryModeSettings, "sportCastQueryModeSettings");
        this.stepGoal = stepGoal;
        this.calorieGoal = calorieGoal;
        this.exerciseTimeGoal = exerciseTimeGoal;
        this.activityGoal = activityGoal;
        this.sedentary = sedentary;
        this.activityNotification = activityNotification;
        this.fallDown = fallDown;
        this.autoMeasureHeartRate = autoMeasureHeartRate;
        this.quietHeartRate = quietHeartRate;
        this.sportsHeartRate = sportsHeartRate;
        this.afib = afib;
        this.stressAutoMeasure = stressAutoMeasure;
        this.breatheRelax = breatheRelax;
        this.spo2AllDayMonitor = spo2AllDayMonitor;
        this.wristTemperature = wristTemperature;
        this.osa = osa;
        this.spo2 = spo2;
        this.breatheRate = breatheRate;
        this.sleepRem = sleepRem;
        this.sportsAutoPause = sportsAutoPause;
        this.sportsAutoRecognize = sportsAutoRecognize;
        this.sportsVoiceBroadcast = sportsVoiceBroadcast;
        this.doubleClickVoiceBroadcast = doubleClickVoiceBroadcast;
        this.buttonToPauseOrResume = buttonToPauseOrResume;
        this.continueSportRemindSettings = continueSportRemindSettings;
        this.endSportRemindSettings = endSportRemindSettings;
        this.measureUnitSettings = measureUnitSettings;
        this.meditationBreathSettings = meditationBreathSettings;
        this.achievementReminderSettings = achievementReminderSettings;
        this.menstrualCycleSettings = menstrualCycleSettings;
        this.newGoalSettingSelected = newGoalSettingSelected;
        this.sunshineDurationSettings = sunshineDurationSettings;
        this.regularEarlyBedtimeSettings = regularEarlyBedtimeSettings;
        this.sportCastQueryModeSettings = sportCastQueryModeSettings;
    }

    public /* synthetic */ DeviceSettings(xcl xclVar, gq2 gq2Var, o77 o77Var, is isVar, qvh qvhVar, os osVar, qe7 qe7Var, fw0 fw0Var, hkf hkfVar, zyk zykVar, s0 s0Var, thl thlVar, w12 w12Var, evj evjVar, uyp uypVar, hrd hrdVar, hxj hxjVar, v12 v12Var, l9j l9jVar, hyk hykVar, jyk jykVar, h3l h3lVar, wh6 wh6Var, x42 x42Var, c74 c74Var, px6 px6Var, flb flbVar, ktb ktbVar, jr jrVar, dxb dxbVar, msc mscVar, ivl ivlVar, qrg qrgVar, v1k v1kVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new xcl() : xclVar, (i & 2) != 0 ? new gq2() : gq2Var, (i & 4) != 0 ? new o77() : o77Var, (i & 8) != 0 ? new is() : isVar, (i & 16) != 0 ? new qvh() : qvhVar, (i & 32) != 0 ? new os() : osVar, (i & 64) != 0 ? new qe7() : qe7Var, (i & 128) != 0 ? new fw0() : fw0Var, (i & 256) != 0 ? new hkf() : hkfVar, (i & 512) != 0 ? new zyk() : zykVar, (i & 1024) != 0 ? new s0() : s0Var, (i & 2048) != 0 ? new thl() : thlVar, (i & 4096) != 0 ? new w12() : w12Var, (i & 8192) != 0 ? new evj() : evjVar, (i & 16384) != 0 ? new uyp() : uypVar, (i & 32768) != 0 ? new hrd() : hrdVar, (i & 65536) != 0 ? new hxj() : hxjVar, (i & 131072) != 0 ? new v12() : v12Var, (i & 262144) != 0 ? new l9j() : l9jVar, (i & 524288) != 0 ? new hyk() : hykVar, (i & 1048576) != 0 ? new jyk() : jykVar, (i & 2097152) != 0 ? new h3l() : h3lVar, (i & 4194304) != 0 ? new wh6() : wh6Var, (i & 8388608) != 0 ? new x42() : x42Var, (i & 16777216) != 0 ? new c74() : c74Var, (i & 33554432) != 0 ? new px6() : px6Var, (i & 67108864) != 0 ? new flb() : flbVar, (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? new ktb() : ktbVar, (i & 268435456) != 0 ? new jr() : jrVar, (i & 536870912) != 0 ? new dxb() : dxbVar, (i & 1073741824) != 0 ? new msc() : mscVar, (i & Integer.MIN_VALUE) != 0 ? new ivl() : ivlVar, (i2 & 1) != 0 ? new qrg() : qrgVar, (i2 & 2) != 0 ? new v1k() : v1kVar);
    }
}
