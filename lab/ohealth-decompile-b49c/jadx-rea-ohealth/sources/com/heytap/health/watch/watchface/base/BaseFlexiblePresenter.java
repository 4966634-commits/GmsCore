package com.heytap.health.watch.watchface.base;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coloros.sceneservice.BuildConfig;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseFlexiblePresenter;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumInfoExtraData;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumTimeBean;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.heytap.health.watch.watchface.business.flexible.bean.TimeStyleDesc;
import com.heytap.health.watch.watchface.business.flexible.bean.a;
import com.heytap.health.watch.watchface.business.flexible.engine.compress.CompressType;
import com.heytap.health.watch.watchface.business.flexible.service.Params;
import com.heytap.health.watch.watchface.business.flexible.service.Task;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.view.ClipImageView;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.LangDesc;
import com.oplus.aiunit.vision.MediaSource;
import com.oplus.aiunit.vision.Patch;
import com.oplus.aiunit.vision.TimeStyleBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.br3;
import com.oplus.aiunit.vision.cp9;
import com.oplus.aiunit.vision.cxe;
import com.oplus.aiunit.vision.d40;
import com.oplus.aiunit.vision.d4e;
import com.oplus.aiunit.vision.e6c;
import com.oplus.aiunit.vision.h7l;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.iop;
import com.oplus.aiunit.vision.ixa;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lp7;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.oop;
import com.oplus.aiunit.vision.rvo;
import com.oplus.aiunit.vision.s6;
import com.oplus.aiunit.vision.sz3;
import com.oplus.aiunit.vision.tz3;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.vxo;
import com.oplus.aiunit.vision.wg1;
import com.oplus.aiunit.vision.wqa;
import com.oplus.aiunit.vision.xmp;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\b'\u0018\u0000 Ã\u0001*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004Ä\u0001Å\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J/\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"JC\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110(2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00110%j\b\u0012\u0004\u0012\u00020\u0011`&H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u00010/H\u0014¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0004¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0004¢\u0006\u0004\b4\u0010\u0005J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0004¢\u0006\u0004\b<\u0010=J\r\u0010?\u001a\u00020>¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0006H\u0004¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0007¢\u0006\u0004\bB\u0010\u0005J'\u0010G\u001a\u00020F2\u0006\u0010C\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00172\u0006\u0010E\u001a\u00020\u0017H\u0004¢\u0006\u0004\bG\u0010HJ+\u0010K\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000f052\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000f05H\u0007¢\u0006\u0004\bK\u0010LJ\u001d\u0010O\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00172\u0006\u0010N\u001a\u00020\u000f¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0006H\u0004¢\u0006\u0004\bQ\u0010\u0005J\u001d\u0010T\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u0017¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u0017¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u0011¢\u0006\u0004\bZ\u0010[J\u001d\u0010^\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\u0015\u0010a\u001a\u00020\u00062\u0006\u0010`\u001a\u00020\u0017¢\u0006\u0004\ba\u0010XJ\u001d\u0010c\u001a\u00020\u00062\u0006\u0010`\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u0017¢\u0006\u0004\bc\u0010UJ%\u0010e\u001a\u00020\u00062\u0006\u0010`\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u00172\u0006\u0010d\u001a\u00020\u0011¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020>¢\u0006\u0004\bg\u0010@J\r\u0010h\u001a\u00020\u0017¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u0006H\u0017¢\u0006\u0004\bj\u0010\u0005J'\u0010n\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u00112\u0006\u0010m\u001a\u00020\u0011H\u0004¢\u0006\u0004\bn\u0010oJo\u0010v\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\u00112\u0006\u0010q\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u00112\u0016\u0010s\u001a\u0012\u0012\u0004\u0012\u00020\u00110%j\b\u0012\u0004\u0012\u00020\u0011`&2\u0016\u0010t\u001a\u0012\u0012\u0004\u0012\u00020\u00110%j\b\u0012\u0004\u0012\u00020\u0011`&2\u0006\u0010u\u001a\u00020\u0011H\u0004¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\u0006H\u0016¢\u0006\u0004\bx\u0010\u0005J\u000f\u0010y\u001a\u00020\u0006H\u0016¢\u0006\u0004\by\u0010\u0005J\u000f\u0010{\u001a\u00020zH&¢\u0006\u0004\b{\u0010|JJ\u0010\u007f\u001a4\u00120\u0012.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00110%j\b\u0012\u0004\u0012\u00020\u0011`&\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00110%j\b\u0012\u0004\u0012\u00020\u0011`&0(0~2\u0006\u0010}\u001a\u00020\u0011H&¢\u0006\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010[R*\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0087\u0001\u0010\u0082\u0001\u001a\u0006\b\u0088\u0001\u0010\u0084\u0001\"\u0005\b\u0089\u0001\u0010[R*\u0010\u0090\u0001\u001a\u0004\u0018\u00010z8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010|\"\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00018\u0004X\u0084\u0004¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u00108R \u0010\u009c\u0001\u001a\u00030\u0097\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010¢\u0001\u001a\u00030\u009d\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R \u0010¨\u0001\u001a\u00030£\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R*\u0010°\u0001\u001a\u00030©\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R&\u0010´\u0001\u001a\u00020>8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0004\b1\u0010\u000e\u001a\u0005\b±\u0001\u0010@\"\u0006\b²\u0001\u0010³\u0001R'\u0010¸\u0001\u001a\u00020>8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0005\bµ\u0001\u0010\u000e\u001a\u0005\b¶\u0001\u0010@\"\u0006\b·\u0001\u0010³\u0001R'\u0010¼\u0001\u001a\u00020>8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0005\b¹\u0001\u0010\u000e\u001a\u0005\bº\u0001\u0010@\"\u0006\b»\u0001\u0010³\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u0082\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010\u0082\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010\u0082\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter;", "Lcom/oplus/aiunit/vision/cp9;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/oplus/aiunit/vision/wg1;", "<init>", "()V", "", "P0", "F0", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "wfBean", "E0", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;)V", "Q0", "Z", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "imageItem", "", "s0", "(Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;)Ljava/lang/String;", "W0", "(Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;)V", "Y0", "", "resultCode", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;", "wfStatusBean", "Lkotlin/Function0;", "callback", "X0", "(ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;Lkotlin/jvm/functions/Function0;)V", "Ljava/util/Locale;", CityBean.LOCALE, "k0", "(Ljava/util/Locale;)Ljava/lang/String;", "baseCachePath", "flexiblePackageName", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "cacheSrcArray", "Lkotlin/Pair;", "h0", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Lkotlin/Pair;", "Landroid/content/Intent;", "intent", "k", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "C", "(Landroid/os/Bundle;)V", "z0", "T0", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "i0", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/sen;", "timeStyleBean", "Landroid/graphics/Bitmap;", "t0", "(Lcom/oplus/aiunit/vision/sen;)Landroid/graphics/Bitmap;", "", "x0", "()Z", "c0", "G0", "imgPath", "targetWidth", "targetHeight", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/view/ClipImageView$CropParams;", "e0", "(Ljava/lang/String;II)Lcom/heytap/health/watch/watchface/business/watchfacecenter/view/ClipImageView$CropParams;", "cutList", "allList", "J0", "(Ljava/util/List;Ljava/util/List;)V", "index", "item", "I0", "(ILcom/heytap/health/watch/watchface/business/album/bean/ImageItem;)V", "V0", "style", "type", "O0", "(II)V", "position", "N0", "(I)V", "color", "M0", "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "dataBean", "B0", "(ILcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;)V", "slotId", "A0", "providerId", "D0", "widgetName", "C0", "(IILjava/lang/String;)V", "y0", "d0", "()I", "L0", "wfUniqueId", "wfVersion", "outResPath", "w0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "templateResPath", "previewFilePath", "editFilePath", "srcArray", "firstFrameSrcArray", "outputDirPath", "f0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Ljava/lang/String;", "K", "u0", "Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$b;", "j0", "()Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$b;", "basePath", "Lcom/oplus/aiunit/vision/ocd;", "g0", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "u", "Ljava/lang/String;", "o0", "()Ljava/lang/String;", "setMFlexiblePackageName", "mFlexiblePackageName", "v", "n0", "setMExtraInfo", "mExtraInfo", "w", "Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$b;", "getMFlexibleDesc", "setMFlexibleDesc", "(Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$b;)V", "mFlexibleDesc", "", "Lcom/oplus/aiunit/vision/d40;", "x", "Ljava/util/List;", "q0", "mPreviewList", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "y", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "p0", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "mPhotoBean", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "z", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "r0", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "mTimeBean", "Lcom/heytap/health/watch/watchface/business/flexible/bean/a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/watch/watchface/business/flexible/bean/a;", "l0", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/a;", "mComplicationBean", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;", "B", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;", "m0", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;", "R0", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;)V", "mConfigDataSnapshot", "getMIsTransferring", "S0", "(Z)V", "mIsTransferring", "D", "getMEditMode", "setMEditMode", "mEditMode", ExifInterface.LONGITUDE_EAST, "getMLastInstallSuccess", "setMLastInstallSuccess", "mLastInstallSuccess", UserInfo.SEX_FEMALE, "mCurrentTaskUniqueId", "G", "mCurrentTaskPreviewPath", "H", "mCurrentTaskResPath", "I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseFlexiblePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFlexiblePresenter.kt\ncom/heytap/health/watch/watchface/base/BaseFlexiblePresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,983:1\n1878#2,2:984\n1869#2,2:986\n1869#2,2:988\n1880#2:990\n1869#2,2:991\n1878#2,3:993\n1869#2,2:996\n1869#2,2:999\n1193#2,2:1001\n1267#2,4:1003\n1563#2:1007\n1634#2,3:1008\n1869#2,2:1011\n1869#2,2:1013\n1#3:998\n*S KotlinDebug\n*F\n+ 1 BaseFlexiblePresenter.kt\ncom/heytap/health/watch/watchface/base/BaseFlexiblePresenter\n*L\n288#1:984,2\n290#1:986,2\n303#1:988,2\n288#1:990\n558#1:991,2\n572#1:993,3\n604#1:996,2\n613#1:999,2\n887#1:1001,2\n887#1:1003,4\n907#1:1007\n907#1:1008,3\n351#1:1011,2\n464#1:1013,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class BaseFlexiblePresenter<V extends cp9> extends wg1<V> {
    public static final int L = 8;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean mIsTransferring;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean mEditMode;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public String mCurrentTaskUniqueId;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public String mCurrentTaskPreviewPath;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public String mCurrentTaskResPath;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public String mFlexiblePackageName;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public String mExtraInfo;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public b mFlexibleDesc;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final List<d40> mPreviewList = new ArrayList();

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final AlbumPhotoBean mPhotoBean = new AlbumPhotoBean();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final AlbumTimeBean mTimeBean = new AlbumTimeBean();

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final a mComplicationBean = new a();

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public AlbumInfoExtraData mConfigDataSnapshot = new AlbumInfoExtraData(null, null, null, 7, null);

    /* renamed from: E, reason: from kotlin metadata */
    public boolean mLastInstallSuccess = true;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$b;", "", "", "type", "nameRes", "sourceMaxLimit", "Lkotlin/Function0;", "", "getNewPackageFunc", "<init>", "(IIILkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "()I", "b", "c", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final int type;

        /* renamed from: b, reason: from kotlin metadata */
        public final int nameRes;

        /* renamed from: c, reason: from kotlin metadata */
        public final int sourceMaxLimit;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Function0<String> getNewPackageFunc;

        public b(int i, int i2, int i3, @NotNull Function0<String> getNewPackageFunc) {
            Intrinsics.checkNotNullParameter(getNewPackageFunc, "getNewPackageFunc");
            this.type = i;
            this.nameRes = i2;
            this.sourceMaxLimit = i3;
            this.getNewPackageFunc = getNewPackageFunc;
        }

        @NotNull
        public final Function0<String> a() {
            return this.getNewPackageFunc;
        }

        /* renamed from: b, reason: from getter */
        public final int getNameRes() {
            return this.nameRes;
        }

        /* renamed from: c, reason: from getter */
        public final int getSourceMaxLimit() {
            return this.sourceMaxLimit;
        }

        /* renamed from: d, reason: from getter */
        public final int getType() {
            return this.type;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ BaseFlexiblePresenter<V> i;

        public c(BaseFlexiblePresenter<V> baseFlexiblePresenter) {
            this.i = baseFlexiblePresenter;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            cp9 cp9Var;
            Intrinsics.checkNotNullParameter(it, "it");
            cp9 cp9Var2 = (cp9) this.i.i.get();
            if (cp9Var2 != null) {
                cp9Var2.E8();
            }
            Reference reference = this.i.i;
            if (reference != null && (cp9Var = (cp9) reference.get()) != null) {
                cp9Var.y9(this.i.getMPhotoBean());
            }
            this.i.V0();
            this.i.c0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ BaseFlexiblePresenter<V> i;

        public d(BaseFlexiblePresenter<V> baseFlexiblePresenter) {
            this.i = baseFlexiblePresenter;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            String TAG = this.i.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.g(TAG, "onPhotoAdd " + e);
            cp9 cp9Var = (cp9) this.i.i.get();
            if (cp9Var != null) {
                cp9Var.E8();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ BaseFlexiblePresenter<V> i;

        public e(BaseFlexiblePresenter<V> baseFlexiblePresenter) {
            this.i = baseFlexiblePresenter;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            cp9 cp9Var;
            Intrinsics.checkNotNullParameter(it, "it");
            cp9 cp9Var2 = (cp9) this.i.i.get();
            if (cp9Var2 != null) {
                cp9Var2.E8();
            }
            Reference reference = this.i.i;
            if (reference != null && (cp9Var = (cp9) reference.get()) != null) {
                cp9Var.y9(this.i.getMPhotoBean());
            }
            this.i.V0();
            this.i.c0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ BaseFlexiblePresenter<V> i;

        public f(BaseFlexiblePresenter<V> baseFlexiblePresenter) {
            this.i = baseFlexiblePresenter;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            cp9 cp9Var = (cp9) this.i.i.get();
            if (cp9Var != null) {
                cp9Var.E8();
            }
            String TAG = this.i.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.g(TAG, "onPhotoCut exception " + it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public final /* synthetic */ BaseFlexiblePresenter<V> i;
        public final /* synthetic */ BaseWatchFaceBean j;

        public g(BaseFlexiblePresenter<V> baseFlexiblePresenter, BaseWatchFaceBean baseWatchFaceBean) {
            this.i = baseFlexiblePresenter;
            this.j = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean bool) {
            cp9 cp9Var;
            BaseFlexiblePresenter<V> baseFlexiblePresenter = this.i;
            oop.b(baseFlexiblePresenter.q, baseFlexiblePresenter.mCurrentTaskUniqueId, this.j.getCurrentStyleIndex());
            h7l.a(-1, 4);
            cxe.e().h();
            Reference reference = this.i.i;
            if (reference == null || (cp9Var = (cp9) reference.get()) == null) {
                return;
            }
            String string = this.i.i().getString(R$string.watch_face_install_had_apply);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            cp9Var.g6(0, string, 0.0f, false);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public final /* synthetic */ BaseFlexiblePresenter<V> i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;

        public h(BaseFlexiblePresenter<V> baseFlexiblePresenter, String str, String str2) {
            this.i = baseFlexiblePresenter;
            this.j = str;
            this.k = str2;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Pair<? extends ArrayList<String>, ? extends ArrayList<String>> pair) throws Throwable {
            Intrinsics.checkNotNullParameter(pair, "pair");
            ArrayList<String> first = pair.getFirst();
            ArrayList<String> second = pair.getSecond();
            String TAG = this.i.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.a(TAG, "fromSourceObservable srcArray " + first + " firstFrameSrcArray " + second);
            sz3 sz3Var = sz3.a;
            ufl uflVarN = this.i.q.n();
            Intrinsics.checkNotNullExpressionValue(uflVarN, "getStoreHelper(...)");
            String strL = sz3Var.l(uflVarN, this.i.getMTimeBean().getTimeStyle(), new TimeStyleDesc(this.i.getMTimeBean().getPosition(), this.i.getMTimeBean().getTimeType()));
            String str = this.i.q.n().o() + "/";
            BaseFlexiblePresenter<V> baseFlexiblePresenter = this.i;
            String str2 = this.j;
            String mFlexiblePackageName = baseFlexiblePresenter.getMFlexiblePackageName();
            Intrinsics.checkNotNull(mFlexiblePackageName);
            Pair pairH0 = baseFlexiblePresenter.h0(str2, mFlexiblePackageName, second);
            String TAG2 = this.i.k;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            hnp.a(TAG2, "start pack cacheSrcArray " + first);
            List<String> allResource = this.i.getMPhotoBean().getAllResource();
            allResource.clear();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(first);
            linkedHashSet.addAll(second);
            allResource.addAll(CollectionsKt.toList(linkedHashSet));
            BaseFlexiblePresenter<V> baseFlexiblePresenter2 = this.i;
            String str3 = (String) pairH0.getFirst();
            String str4 = (String) pairH0.getSecond();
            String mFlexiblePackageName2 = this.i.getMFlexiblePackageName();
            Intrinsics.checkNotNull(mFlexiblePackageName2);
            String strF0 = baseFlexiblePresenter2.f0(strL, str3, str4, mFlexiblePackageName2, this.k, first, second, str);
            this.i.mCurrentTaskPreviewPath = (String) pairH0.getFirst();
            this.i.mCurrentTaskResPath = strF0;
            BaseFlexiblePresenter<V> baseFlexiblePresenter3 = this.i;
            String str5 = baseFlexiblePresenter3.mCurrentTaskUniqueId;
            Intrinsics.checkNotNull(str5);
            baseFlexiblePresenter3.w0(str5, this.k, strF0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public final /* synthetic */ BaseFlexiblePresenter<V> i;

        public i(BaseFlexiblePresenter<V> baseFlexiblePresenter) {
            this.i = baseFlexiblePresenter;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            String TAG = this.i.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.g(TAG, "onSetCurrent error " + error);
            this.i.S0(false);
            iin.e(WfInstallExceptionType.getTips(WfInstallExceptionType.EXCEPTION_UNKNOWN));
            V vJ = this.i.j();
            if (vJ != null) {
                String string = jf8.a().getString(R$string.watch_face_install_apply);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                vJ.g6(0, string, 0.0f, true);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexiblePresenter$j", "Lcom/oplus/aiunit/vision/s6;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "reason", "b", "(I)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class j extends s6 {
        public final /* synthetic */ BaseFlexiblePresenter<V> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Proto.WatchFaceMessage watchFaceMessage, BaseFlexiblePresenter<V> baseFlexiblePresenter) {
            super(watchFaceMessage);
            this.e = baseFlexiblePresenter;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            String TAG = this.e.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.d(TAG, "[onSendSuccess] ");
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int reason) {
            String TAG = this.e.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.g(TAG, "[onSendFail] --> sync edit start:" + reason);
        }
    }

    public static final void H0(BaseFlexiblePresenter baseFlexiblePresenter, add emitter) throws Throwable {
        float screenWidth;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        List<ImageItem> listJ = a3a.g().j();
        Intrinsics.checkNotNullExpressionValue(listJ, "getSelectedImages(...)");
        List<ImageItem> listAsReversedMutable = CollectionsKt.asReversedMutable(listJ);
        for (ImageItem imageItem : listAsReversedMutable) {
            String strN = baseFlexiblePresenter.q.n().n();
            String strN2 = lp7.n(baseFlexiblePresenter.i(), Uri.parse(imageItem.mUriPath));
            ClipImageView.CropParams cropParamsE0 = imageItem.mExtraParams;
            if (cropParamsE0 == null) {
                String TAG = baseFlexiblePresenter.k;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                hnp.d(TAG, "imageItem.extraParams is null and to create default cut");
                Intrinsics.checkNotNull(strN2);
                cropParamsE0 = baseFlexiblePresenter.e0(strN2, baseFlexiblePresenter.l.getScreenWidth(), baseFlexiblePresenter.l.getScreenHeight());
                imageItem.mExtraParams = cropParamsE0;
                screenWidth = 1.0f;
            } else if (!cropParamsE0.cropDone) {
                screenWidth = cropParamsE0.cropPreviewWidth / baseFlexiblePresenter.l.getScreenWidth();
            }
            float f2 = screenWidth;
            String TAG2 = baseFlexiblePresenter.k;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            hnp.d(TAG2, "onPhotoAdd cropParams " + cropParamsE0);
            if (cropParamsE0 != null) {
                ixa ixaVar = ixa.a;
                Intrinsics.checkNotNull(strN2);
                Intrinsics.checkNotNull(strN);
                Pair<String, String> pairA = ixaVar.a(strN2, strN, cropParamsE0.previewWidth, cropParamsE0.previewHeight, cropParamsE0.cropPreviewWidth, cropParamsE0.cropPreviewHeight, cropParamsE0.cropLeft, cropParamsE0.cropTop, f2);
                String TAG3 = baseFlexiblePresenter.k;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                hnp.a(TAG3, "onPhotoCut LivePhotoUtil.crop result " + pairA + " ");
                if (pairA != null) {
                    imageItem.mExtraParams.cropDone = true;
                    imageItem.mCutPath = pairA.getFirst();
                    if (!TextUtils.isEmpty(pairA.getSecond())) {
                        imageItem.mIsLivePhoto = true;
                        imageItem.mVideoPath = pairA.getSecond();
                    }
                }
            }
        }
        ArrayList<ImageItem> photos = baseFlexiblePresenter.mPhotoBean.getPhotos();
        photos.clear();
        photos.addAll(listAsReversedMutable);
        emitter.onNext(Boolean.TRUE);
        emitter.onComplete();
    }

    public static final void K0(List list, List list2, BaseFlexiblePresenter baseFlexiblePresenter, add emitter) throws Throwable {
        Object next;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ImageItem imageItem = (ImageItem) it.next();
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    if (Intrinsics.areEqual(((ImageItem) next).mUriPath, imageItem.mUriPath)) {
                        break;
                    }
                }
            }
            ImageItem imageItem2 = (ImageItem) next;
            if (imageItem2 != null) {
                ClipImageView.CropParams cropParams = imageItem.mExtraParams;
                imageItem2.mExtraParams = cropParams;
                if (!cropParams.cropDone) {
                    String strN = baseFlexiblePresenter.q.n().n();
                    String strS0 = baseFlexiblePresenter.s0(imageItem2);
                    if (strS0 != null) {
                        ixa ixaVar = ixa.a;
                        Intrinsics.checkNotNull(strN);
                        int i2 = cropParams.previewWidth;
                        int i3 = cropParams.previewHeight;
                        int i4 = cropParams.cropPreviewWidth;
                        Pair<String, String> pairA = ixaVar.a(strS0, strN, i2, i3, i4, cropParams.cropPreviewHeight, cropParams.cropLeft, cropParams.cropTop, i4 / baseFlexiblePresenter.l.getScreenWidth());
                        String TAG = baseFlexiblePresenter.k;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        hnp.a(TAG, "onPhotoCut LivePhotoUtil.crop result " + pairA + " ");
                        if (pairA != null) {
                            imageItem2.mExtraParams.cropDone = true;
                            imageItem2.mCutPath = pairA.getFirst();
                            if (!TextUtils.isEmpty(pairA.getSecond())) {
                                imageItem2.mIsLivePhoto = true;
                                imageItem2.mVideoPath = pairA.getSecond();
                            }
                        }
                    }
                }
            }
        }
        a3a.g().p(list2);
        a3a.g().c();
        ArrayList<ImageItem> photos = baseFlexiblePresenter.mPhotoBean.getPhotos();
        photos.clear();
        photos.addAll(a3a.g().j());
        emitter.onNext(Boolean.TRUE);
        emitter.onComplete();
    }

    public static final Unit U0(BaseFlexiblePresenter baseFlexiblePresenter, BaseWatchFaceBean baseWatchFaceBean, boolean z) {
        if (z) {
            baseFlexiblePresenter.F0();
        } else {
            baseFlexiblePresenter.E0(baseWatchFaceBean);
        }
        return Unit.INSTANCE;
    }

    public static final void a0(final BaseFlexiblePresenter baseFlexiblePresenter, int i2, WfStatusBean wfStatusBean) {
        if (wfStatusBean == null || !TextUtils.equals(wfStatusBean.getUniqueId(), baseFlexiblePresenter.mCurrentTaskUniqueId)) {
            return;
        }
        String TAG = baseFlexiblePresenter.k;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "addStatusListener resultCode " + i2 + " wfStatusBean " + wfStatusBean);
        baseFlexiblePresenter.X0(i2, wfStatusBean, new Function0() { // from class: com.oplus.aiunit.vision.f91
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFlexiblePresenter.b0(this.i);
            }
        });
    }

    public static final Unit b0(BaseFlexiblePresenter baseFlexiblePresenter) {
        if (baseFlexiblePresenter.mPhotoBean.getSource() == 0) {
            baseFlexiblePresenter.mPhotoBean.setDate("");
            baseFlexiblePresenter.mPhotoBean.setName("");
            baseFlexiblePresenter.mPhotoBean.setCoverPath("");
        }
        baseFlexiblePresenter.mEditMode = true;
        return Unit.INSTANCE;
    }

    public static final Unit v0(BaseFlexiblePresenter baseFlexiblePresenter, boolean z) {
        if (z) {
            baseFlexiblePresenter.mIsTransferring = true;
        }
        return Unit.INSTANCE;
    }

    public final void A0(int slotId) {
        Object next;
        cp9 cp9Var;
        Iterator<T> it = this.mComplicationBean.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ComplicationSummaryBean) next).getSlotId() == slotId) {
                    break;
                }
            }
        }
        ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) next;
        if (complicationSummaryBean == null) {
            return;
        }
        int iIndexOf = this.mComplicationBean.b().indexOf(complicationSummaryBean);
        Iterator<T> it2 = this.mPreviewList.iterator();
        while (it2.hasNext()) {
            ((d40) it2.next()).i(iIndexOf);
        }
        Reference reference = this.i;
        if (reference == null || (cp9Var = (cp9) reference.get()) == null) {
            return;
        }
        cp9Var.K6(this.mPreviewList);
    }

    public final void B0(int index, @NotNull ComplicationSummaryBean dataBean) {
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        Iterator<T> it = this.mPreviewList.iterator();
        while (it.hasNext()) {
            ((d40) it.next()).j(index);
        }
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void C(@Nullable Bundle savedInstanceState) {
        Q0();
        Z();
        tz3 tz3Var = tz3.a;
        ufl uflVarN = this.q.n();
        Intrinsics.checkNotNullExpressionValue(uflVarN, "getStoreHelper(...)");
        tz3Var.i(uflVarN);
        this.mFlexibleDesc = j0();
        if (TextUtils.isEmpty(this.mFlexiblePackageName)) {
            this.mEditMode = false;
            b bVar = this.mFlexibleDesc;
            Intrinsics.checkNotNull(bVar);
            this.mFlexiblePackageName = bVar.a().invoke();
            z0();
        } else {
            P0();
        }
        String TAG = this.k;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "wf packageName " + this.mFlexiblePackageName);
        String str = this.mCurrentTaskUniqueId;
        if (str != null) {
            com.heytap.health.watch.watchface.business.flexible.service.a.a.o(str, new Function1() { // from class: com.oplus.aiunit.vision.d91
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseFlexiblePresenter.v0(this.i, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public final void C0(int slotId, int providerId, @NotNull String widgetName) {
        Object next;
        cp9 cp9Var;
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Iterator<T> it = this.mComplicationBean.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ComplicationSummaryBean) next).getSlotId() == slotId) {
                    break;
                }
            }
        }
        ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) next;
        if (complicationSummaryBean != null) {
            complicationSummaryBean.setComplicationName(widgetName);
        }
        if (complicationSummaryBean != null) {
            complicationSummaryBean.setProviderId(providerId);
        }
        Reference reference = this.i;
        if (reference != null && (cp9Var = (cp9) reference.get()) != null) {
            cp9Var.c4(this.mComplicationBean.b());
        }
        c0();
    }

    public final void D0(int slotId, int providerId) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new BaseFlexiblePresenter$onComplicationPreview$1(this, providerId, slotId, null), 3, null);
    }

    public final void E0(BaseWatchFaceBean wfBean) {
        boolean z = wfBean != null && wfBean.isCurrent();
        V vJ = j();
        if (vJ != null) {
            String string = z ? jf8.a().getString(R$string.watch_face_install_had_apply) : jf8.a().getString(R$string.watch_face_set_it_as_cur_watch_face);
            Intrinsics.checkNotNull(string);
            vJ.g6(0, string, 0.0f, !z);
        }
    }

    public final void F0() {
        cp9 cp9Var;
        this.mIsTransferring = true;
        Reference reference = this.i;
        if (reference == null || (cp9Var = (cp9) reference.get()) == null) {
            return;
        }
        String string = i().getString(R$string.watch_face_store_install_waiting);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        cp9Var.g6(1, string, 0.0f, false);
    }

    @SuppressLint({"CheckResult"})
    public final void G0() {
        cp9 cp9Var = (cp9) this.i.get();
        if (cp9Var != null) {
            cp9Var.Y();
        }
        Intrinsics.checkNotNullExpressionValue(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.a91
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                BaseFlexiblePresenter.H0(this.a, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).b(new c(this), new d(this)), "subscribe(...)");
    }

    public final void I0(int index, @NotNull ImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        W0(item);
    }

    @SuppressLint({"CheckResult"})
    public final void J0(@NotNull final List<? extends ImageItem> cutList, @NotNull final List<? extends ImageItem> allList) {
        Intrinsics.checkNotNullParameter(cutList, "cutList");
        Intrinsics.checkNotNullParameter(allList, "allList");
        cp9 cp9Var = (cp9) this.i.get();
        if (cp9Var != null) {
            cp9Var.Y();
        }
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.c91
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                BaseFlexiblePresenter.K0(cutList, allList, this, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).b(new e(this), new f(this));
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void K() {
        com.heytap.health.watch.watchface.business.flexible.service.a.a.u(this);
        super.K();
    }

    @SuppressLint({"CheckResult"})
    public void L0() {
        cp9 cp9Var;
        String strGenerateWfUnique = BaseWatchFaceBean.generateWfUnique(this.mFlexiblePackageName);
        this.mCurrentTaskUniqueId = strGenerateWfUnique;
        BaseWatchFaceBean baseWatchFaceBeanA = nto.a(this.q, strGenerateWfUnique);
        br3 br3Var = br3.a;
        Context contextI = i();
        Intrinsics.checkNotNullExpressionValue(contextI, "getContext(...)");
        String deviceMac = getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        if (!br3Var.c(contextI, deviceMac)) {
            String TAG = this.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.g(TAG, "onSetCurrent condition check failed.");
            return;
        }
        if (baseWatchFaceBeanA != null && x0()) {
            iop.w(this.mCurrentTaskUniqueId, baseWatchFaceBeanA.getCurrentStyleIndex()).D0(mqh.d()).h0(mqh.d()).d(new g(this, baseWatchFaceBeanA));
            return;
        }
        if (this.mPhotoBean.getPhotos().size() == 0) {
            iin.e(i().getString(R$string.watch_face_album_need_select));
            return;
        }
        this.mIsTransferring = true;
        Reference reference = this.i;
        if (reference != null && (cp9Var = (cp9) reference.get()) != null) {
            String string = i().getString(R$string.watch_face_store_install_waiting);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            cp9Var.g6(1, string, 0.0f, false);
        }
        String str = this.q.n().n() + "/";
        g0(str).h0(mqh.d()).D0(mqh.d()).b(new h(this, str, BuildConfig.VERSION_NAME), new i(this));
    }

    public final void M0(@NotNull String color) {
        cp9 cp9Var;
        Intrinsics.checkNotNullParameter(color, "color");
        this.mTimeBean.setTimeColor(color);
        Reference reference = this.i;
        if (reference != null && (cp9Var = (cp9) reference.get()) != null) {
            cp9Var.f9(color);
        }
        c0();
    }

    public final void N0(int position) {
        this.mTimeBean.setPosition(position);
        Y0();
        c0();
    }

    public final void O0(int style, int type) {
        this.mTimeBean.setTimeStyle(style);
        this.mTimeBean.setTimeType(type);
        Y0();
        c0();
    }

    public final void P0() {
        this.mEditMode = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new BaseFlexiblePresenter$parseConfigToEditMode$1(this, null), 3, null);
    }

    public final void Q0() {
        Proto.WidgetListSupportRequest.Builder builderNewBuilder = Proto.WidgetListSupportRequest.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        builderNewBuilder.setSlotId(0);
        builderNewBuilder.setWidgetMode(13);
        Proto.MessageEnhanceBody messageEnhanceBodyBuild = Proto.MessageEnhanceBody.newBuilder().setWidgetListSupportRequest(builderNewBuilder).build();
        Intrinsics.checkNotNullExpressionValue(messageEnhanceBodyBuild, "build(...)");
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(27, messageEnhanceBodyBuild);
        Intrinsics.checkNotNullExpressionValue(watchFaceMessageB, "buildEnhanceMessage(...)");
        e6c.b().i(watchFaceMessageB, new j(watchFaceMessageB, this));
    }

    public final void R0(@NotNull AlbumInfoExtraData albumInfoExtraData) {
        Intrinsics.checkNotNullParameter(albumInfoExtraData, "<set-?>");
        this.mConfigDataSnapshot = albumInfoExtraData;
    }

    public final void S0(boolean z) {
        this.mIsTransferring = z;
    }

    public final void T0() {
        String strGenerateWfUnique = BaseWatchFaceBean.generateWfUnique(this.mFlexiblePackageName);
        final BaseWatchFaceBean baseWatchFaceBeanA = nto.a(this.q, strGenerateWfUnique);
        if (TextUtils.isEmpty(this.mFlexiblePackageName) || TextUtils.isEmpty(this.mCurrentTaskPreviewPath)) {
            E0(baseWatchFaceBeanA);
            return;
        }
        com.heytap.health.watch.watchface.business.flexible.service.a aVar = com.heytap.health.watch.watchface.business.flexible.service.a.a;
        Intrinsics.checkNotNull(strGenerateWfUnique);
        aVar.o(strGenerateWfUnique, new Function1() { // from class: com.oplus.aiunit.vision.b91
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFlexiblePresenter.U0(this.i, baseWatchFaceBeanA, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void V0() {
        W0(!this.mPhotoBean.getPhotos().isEmpty() ? (ImageItem) CollectionsKt.first((List) this.mPhotoBean.getPhotos()) : null);
    }

    public final void W0(ImageItem imageItem) {
        cp9 cp9Var;
        String str = "";
        String str2 = imageItem == null ? "" : !TextUtils.isEmpty(imageItem.mCutPath) ? imageItem.mCutPath : imageItem.mPath;
        if (imageItem != null && !TextUtils.isEmpty(imageItem.mVideoPath)) {
            str = imageItem.mVideoPath;
        }
        for (d40 d40Var : this.mPreviewList) {
            Intrinsics.checkNotNull(str2);
            Intrinsics.checkNotNull(str);
            d40Var.l(new MediaSource(str2, str));
        }
        Reference reference = this.i;
        if (reference == null || (cp9Var = (cp9) reference.get()) == null) {
            return;
        }
        cp9Var.K6(this.mPreviewList);
    }

    public final void X0(int resultCode, WfStatusBean wfStatusBean, Function0<Unit> callback) {
        cp9 cp9Var;
        cp9 cp9Var2;
        Reference reference;
        cp9 cp9Var3;
        if (resultCode == WfInstallExceptionType.NORMAL.getValue()) {
            Intrinsics.checkNotNull(wfStatusBean);
            int status = wfStatusBean.getStatus();
            if (status == 4) {
                Reference reference2 = this.i;
                if (reference2 != null && (cp9Var = (cp9) reference2.get()) != null) {
                    cp9Var.g6(1, wfStatusBean.getProcess() + "%", wfStatusBean.getProcess(), false);
                }
            } else if (status == 6) {
                Reference reference3 = this.i;
                if (reference3 != null && (cp9Var2 = (cp9) reference3.get()) != null) {
                    String string = i().getString(R$string.watch_face_store_install_appling);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    cp9Var2.g6(0, string, 0.0f, false);
                }
                this.mIsTransferring = false;
                this.mLastInstallSuccess = true;
                this.mConfigDataSnapshot.copyFrom(new AlbumInfoExtraData(this.mPhotoBean, this.mTimeBean, this.mComplicationBean.b()));
                callback.invoke();
            } else if (status == 7 && (reference = this.i) != null && (cp9Var3 = (cp9) reference.get()) != null) {
                String string2 = i().getString(R$string.watch_face_install_had_apply);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                cp9Var3.g6(0, string2, 0.0f, false);
            }
        } else {
            this.mIsTransferring = false;
            this.mLastInstallSuccess = false;
            iin.e(WfInstallExceptionType.getTips(resultCode));
            V vJ = j();
            if (vJ != null) {
                String string3 = jf8.a().getString(R$string.watch_face_install_apply);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                vJ.g6(0, string3, 0.0f, true);
            }
        }
        String TAG = this.k;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.g(TAG, "install wf resultCode " + resultCode + "  wfStatusBean " + wfStatusBean);
    }

    public final void Y0() {
        cp9 cp9Var;
        int i2 = 0;
        for (Object obj : this.mPreviewList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            d40 d40Var = (d40) obj;
            if (i2 == 0) {
                d40Var.m(t0(tz3.a.f(this.mTimeBean.getPosition(), this.mTimeBean.getTimeStyle())));
            } else {
                d40Var.m(t0(tz3.a.d(this.mTimeBean.getPosition(), this.mTimeBean.getTimeStyle())));
            }
            d40Var.n(this.mTimeBean.getTimeType());
            i2 = i3;
        }
        Reference reference = this.i;
        if (reference == null || (cp9Var = (cp9) reference.get()) == null) {
            return;
        }
        cp9Var.K6(this.mPreviewList);
    }

    public final void Z() {
        com.heytap.health.watch.watchface.business.flexible.service.a.a.j(this, new xmp.c() { // from class: com.oplus.aiunit.vision.e91
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i2, WfStatusBean wfStatusBean) {
                BaseFlexiblePresenter.a0(this.i, i2, wfStatusBean);
            }
        });
    }

    public final void c0() {
        if (x0()) {
            T0();
            return;
        }
        V vJ = j();
        if (vJ != null) {
            String string = jf8.a().getString(R$string.watch_face_install_apply);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            vJ.g6(0, string, 0.0f, true);
        }
    }

    public final int d0() {
        b bVar = this.mFlexibleDesc;
        Intrinsics.checkNotNull(bVar);
        int sourceMaxLimit = bVar.getSourceMaxLimit();
        if (this.mPhotoBean.getPhotos().size() >= sourceMaxLimit) {
            return sourceMaxLimit;
        }
        return 0;
    }

    @NotNull
    public final ClipImageView.CropParams e0(@NotNull String imgPath, int targetWidth, int targetHeight) {
        float width;
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Bitmap bitmapU = in1.u(imgPath);
        float f2 = targetWidth;
        float f3 = targetHeight;
        int i3 = 0;
        if (bitmapU.getWidth() / bitmapU.getHeight() > f2 / f3) {
            width = bitmapU.getHeight() / f3;
            z = true;
        } else {
            width = bitmapU.getWidth() / f2;
            z = false;
        }
        int iRoundToInt = MathKt.roundToInt(bitmapU.getWidth() / width);
        int iRoundToInt2 = MathKt.roundToInt(bitmapU.getHeight() / width);
        if (z) {
            i3 = (iRoundToInt - targetWidth) / 2;
            i2 = 0;
        } else {
            i2 = (iRoundToInt2 - targetHeight) / 2;
        }
        ClipImageView.CropParams cropParams = new ClipImageView.CropParams();
        cropParams.previewWidth = iRoundToInt;
        cropParams.previewHeight = iRoundToInt2;
        cropParams.cropPreviewWidth = targetWidth;
        cropParams.cropPreviewHeight = targetHeight;
        cropParams.cropLeft = i3;
        cropParams.cropTop = i2;
        return cropParams;
    }

    @NotNull
    public final String f0(@NotNull String templateResPath, @NotNull String previewFilePath, @NotNull String editFilePath, @NotNull String flexiblePackageName, @NotNull String wfVersion, @NotNull ArrayList<String> srcArray, @NotNull ArrayList<String> firstFrameSrcArray, @NotNull String outputDirPath) {
        Intrinsics.checkNotNullParameter(templateResPath, "templateResPath");
        Intrinsics.checkNotNullParameter(previewFilePath, "previewFilePath");
        Intrinsics.checkNotNullParameter(editFilePath, "editFilePath");
        Intrinsics.checkNotNullParameter(flexiblePackageName, "flexiblePackageName");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(srcArray, "srcArray");
        Intrinsics.checkNotNullParameter(firstFrameSrcArray, "firstFrameSrcArray");
        Intrinsics.checkNotNullParameter(outputDirPath, "outputDirPath");
        List<ComplicationSummaryBean> listB = this.mComplicationBean.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listB, 10)), 16));
        for (ComplicationSummaryBean complicationSummaryBean : listB) {
            Pair pair = TuplesKt.to(Integer.valueOf(complicationSummaryBean.getSlotId()), Integer.valueOf(complicationSummaryBean.getProviderId()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        vxo.a aVarE = vxo.INSTANCE.a(templateResPath).i(previewFilePath).c(editFilePath).h(flexiblePackageName).j(wfVersion).e(this.mTimeBean.getTimeColor());
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String strK0 = k0(US);
        Locale CHINESE = Locale.CHINESE;
        Intrinsics.checkNotNullExpressionValue(CHINESE, "CHINESE");
        String strK02 = k0(CHINESE);
        Locale TRADITIONAL_CHINESE = Locale.TRADITIONAL_CHINESE;
        Intrinsics.checkNotNullExpressionValue(TRADITIONAL_CHINESE, "TRADITIONAL_CHINESE");
        String strK03 = k0(TRADITIONAL_CHINESE);
        Locale TAIWAN = Locale.TAIWAN;
        Intrinsics.checkNotNullExpressionValue(TAIWAN, "TAIWAN");
        return aVarE.k(new LangDesc(strK0, strK02, strK03, k0(TAIWAN))).b(linkedHashMap).g((this.mLastInstallSuccess && this.mEditMode) ? Patch.INSTANCE.a(this.mConfigDataSnapshot.getAlbumPhotoBean().getAllResource(), this.mPhotoBean.getAllResource()) : Patch.INSTANCE.b()).d(srcArray, firstFrameSrcArray).f(outputDirPath).a().c(CompressType.BIN);
    }

    @NotNull
    public abstract ocd<Pair<ArrayList<String>, ArrayList<String>>> g0(@NotNull String basePath);

    public final Pair<String, String> h0(String baseCachePath, String flexiblePackageName, ArrayList<String> cacheSrcArray) throws Throwable {
        sz3 sz3Var = sz3.a;
        String strG = sz3Var.g(baseCachePath, flexiblePackageName);
        Bitmap bitmapT0 = t0(tz3.a.f(this.mTimeBean.getPosition(), this.mTimeBean.getTimeStyle()));
        if (this.mTimeBean.getTimeType() == 0) {
            bitmapT0 = in1.e(bitmapT0, this.mTimeBean.getTimeColor());
            Intrinsics.checkNotNullExpressionValue(bitmapT0, "changeColor(...)");
        }
        Bitmap bitmapV = in1.v(in1.E(BitmapFactory.decodeFile(cacheSrcArray.get(0)), this.l.getScreenWidth() / 2), bitmapT0);
        in1.K(bitmapV, strG);
        View viewB7 = j().B7(0);
        String strH = sz3Var.h(strG);
        in1.K(in1.v(bitmapV, in1.U(in1.T(viewB7), this.l.getScreenWidth(), this.l.getScreenHeight())), strH);
        return new Pair<>(strH, strG);
    }

    @NotNull
    public List<com.heytap.health.watch.watchface.business.flexible.bean.b> i0() {
        cp9 cp9Var;
        cp9 cp9Var2;
        tz3 tz3Var = tz3.a;
        Bitmap bitmapT0 = t0(tz3Var.f(this.mTimeBean.getPosition(), this.mTimeBean.getTimeStyle()));
        Bitmap bitmapT02 = t0(tz3Var.d(this.mTimeBean.getPosition(), this.mTimeBean.getTimeStyle()));
        List<d40> list = this.mPreviewList;
        list.clear();
        list.add(new d40(null, bitmapT0, null, null, null, null, jf8.a().getString(R$string.watch_face_normal_style), this.mTimeBean.getTimeType(), null, TypedValues.AttributesType.TYPE_EASING, null));
        list.add(new d40(null, bitmapT02, null, null, null, null, jf8.a().getString(R$string.watch_face_aod_style), this.mTimeBean.getTimeType(), null, TypedValues.AttributesType.TYPE_EASING, null));
        int i2 = 0;
        for (Object obj : this.mComplicationBean.b()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) obj;
            if (complicationSummaryBean.getProviderId() == 0) {
                Iterator<T> it = this.mPreviewList.iterator();
                while (it.hasNext()) {
                    ((d40) it.next()).k(null, i2);
                }
            } else {
                sz3 sz3Var = sz3.a;
                ufl uflVarN = this.q.n();
                Intrinsics.checkNotNullExpressionValue(uflVarN, "getStoreHelper(...)");
                String strO = sz3Var.o(uflVarN, complicationSummaryBean.getProviderId(), complicationSummaryBean.getProviderMode());
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 2;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strO, options);
                Iterator<T> it2 = this.mPreviewList.iterator();
                while (it2.hasNext()) {
                    ((d40) it2.next()).k(bitmapDecodeFile, i2);
                }
            }
            i2 = i3;
        }
        Reference reference = this.i;
        if (reference != null && (cp9Var2 = (cp9) reference.get()) != null) {
            cp9Var2.K6(this.mPreviewList);
        }
        Reference reference2 = this.i;
        if (reference2 != null && (cp9Var = (cp9) reference2.get()) != null) {
            cp9Var.f9(this.mTimeBean.getTimeColor());
        }
        ArrayList arrayList = new ArrayList();
        this.mPhotoBean.setDeviceSupportMemory(this.q.f().a().f());
        this.mPhotoBean.setMaxCount(this.q.f().a().d());
        arrayList.add(this.mPhotoBean);
        arrayList.add(this.mTimeBean);
        arrayList.add(this.mComplicationBean);
        return arrayList;
    }

    @NotNull
    public abstract b j0();

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(@Nullable Intent intent) {
        super.k(intent);
        this.mFlexiblePackageName = oea.h(intent, "key_flexible_package_name");
        this.mExtraInfo = oea.h(intent, "key_flexible_extra");
        String str = this.mFlexiblePackageName;
        if (str != null) {
            this.mCurrentTaskUniqueId = BaseWatchFaceBean.generateWfUnique(str);
        }
        this.mCurrentTaskPreviewPath = oea.h(intent, "key_flexible_preview_path");
        this.mCurrentTaskResPath = oea.h(intent, "key_flexible_res_path");
        String TAG = this.k;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "initArguments packageName " + this.mFlexiblePackageName);
    }

    public final String k0(Locale locale) {
        wqa wqaVar = wqa.a;
        Context contextI = i();
        Intrinsics.checkNotNullExpressionValue(contextI, "getContext(...)");
        b bVar = this.mFlexibleDesc;
        Intrinsics.checkNotNull(bVar);
        return wqaVar.b(contextI, bVar.getNameRes(), locale);
    }

    @NotNull
    /* renamed from: l0, reason: from getter */
    public final a getMComplicationBean() {
        return this.mComplicationBean;
    }

    @NotNull
    /* renamed from: m0, reason: from getter */
    public final AlbumInfoExtraData getMConfigDataSnapshot() {
        return this.mConfigDataSnapshot;
    }

    @Nullable
    /* renamed from: n0, reason: from getter */
    public final String getMExtraInfo() {
        return this.mExtraInfo;
    }

    @Nullable
    /* renamed from: o0, reason: from getter */
    public final String getMFlexiblePackageName() {
        return this.mFlexiblePackageName;
    }

    @NotNull
    /* renamed from: p0, reason: from getter */
    public final AlbumPhotoBean getMPhotoBean() {
        return this.mPhotoBean;
    }

    @NotNull
    public final List<d40> q0() {
        return this.mPreviewList;
    }

    @NotNull
    /* renamed from: r0, reason: from getter */
    public final AlbumTimeBean getMTimeBean() {
        return this.mTimeBean;
    }

    public final String s0(ImageItem imageItem) throws Throwable {
        String strN = lp7.n(i(), Uri.parse(imageItem.mUriPath));
        return strN == null ? imageItem.mCutPath : strN;
    }

    @NotNull
    public final Bitmap t0(@NotNull TimeStyleBean timeStyleBean) {
        Intrinsics.checkNotNullParameter(timeStyleBean, "timeStyleBean");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(timeStyleBean.getSource());
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeFile, "decodeFile(...)");
        return bitmapDecodeFile;
    }

    public void u0() {
    }

    public final void w0(@NotNull String wfUniqueId, @NotNull String wfVersion, @NotNull String outResPath) {
        Intrinsics.checkNotNullParameter(wfUniqueId, "wfUniqueId");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(outResPath, "outResPath");
        WfDownloadInfoBean wfDownloadInfoBean = new WfDownloadInfoBean(wfUniqueId, String.valueOf(d4e.INSTANCE.b(wfVersion)), outResPath, 0, 0);
        wfDownloadInfoBean.setPayStatus(2);
        wfDownloadInfoBean.setWatchKey(this.q.h().getSecretKey());
        wfDownloadInfoBean.setLocalModified(!x0());
        wfDownloadInfoBean.setScreenInfo(new WfDownloadInfoBean.a(s().getScreenWidth(), s().getScreenHeight()));
        wfDownloadInfoBean.setPreviewUrl(this.mCurrentTaskPreviewPath);
        Locale CHINESE = Locale.CHINESE;
        Intrinsics.checkNotNullExpressionValue(CHINESE, "CHINESE");
        wfDownloadInfoBean.setWfName(k0(CHINESE));
        wfDownloadInfoBean.setLocalCreationV2(true);
        String TAG = this.k;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "enqueue infoBean " + wfDownloadInfoBean);
        String str = this.mFlexiblePackageName;
        Intrinsics.checkNotNull(str);
        String str2 = this.mCurrentTaskResPath;
        Intrinsics.checkNotNull(str2);
        String str3 = this.mCurrentTaskPreviewPath;
        Intrinsics.checkNotNull(str3);
        String strE = GsonUtil.e(new AlbumInfoExtraData(this.mPhotoBean, this.mTimeBean, this.mComplicationBean.b()));
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        b bVar = this.mFlexibleDesc;
        Intrinsics.checkNotNull(bVar);
        Params params = new Params(str, str2, str3, strE, bVar.getType());
        com.heytap.health.watch.watchface.business.flexible.service.a aVar = com.heytap.health.watch.watchface.business.flexible.service.a.a;
        String deviceMac = getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        List<BaseWatchFaceBean> listK = this.q.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getFavorites(...)");
        aVar.l(new Task(wfUniqueId, deviceMac, wfDownloadInfoBean, params, listK));
    }

    public final boolean x0() {
        return Intrinsics.areEqual(new AlbumInfoExtraData(this.mPhotoBean, this.mTimeBean, this.mComplicationBean.b()), this.mConfigDataSnapshot);
    }

    /* renamed from: y0, reason: from getter */
    public final boolean getMIsTransferring() {
        return this.mIsTransferring;
    }

    public final void z0() {
        Context contextI = i();
        Intrinsics.checkNotNull(contextI, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((AppCompatActivity) contextI), Dispatchers.getMain(), null, new BaseFlexiblePresenter$loadInitView$1(this, null), 2, null);
    }
}
