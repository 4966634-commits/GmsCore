package com.heytap.health.watchface.provider.nfc;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.Task;
import com.heytap.health.watch.watchface.business.watchfacecenter.view.ClipImageView;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.fluid.WfFileTransInfo;
import com.heytap.health.watchface.fluid.a;
import com.heytap.health.watchface.provider.nfc.BaseNfcShareAction;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.heytap.health.watchface.utils.QuickLinkNotifyHelper;
import com.heytap.health.watchface.utils.WifiP2pHelper;
import com.oplus.aiunit.vision.NfcImageProcessResult;
import com.oplus.aiunit.vision.NfcPackEnv;
import com.oplus.aiunit.vision.NfcPackResult;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.btc;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e4o;
import com.oplus.aiunit.vision.ep7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.ixa;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mop;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.xio;
import com.oplus.aiunit.vision.xmp;
import com.oplus.aiunit.vision.xq5;
import com.oplus.gallery.openapi.OpenApiConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b'\u0018\u0000 c2\u00020\u0001:\u0001wB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010)JU\u00102\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00142<\u00101\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020,0%¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u00040+H\u0002¢\u0006\u0004\b2\u00103J9\u00108\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\b\u0002\u00107\u001a\u00020\u0018H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010\u0003J9\u0010=\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u00142\b\b\u0002\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>J9\u0010?\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u00142\b\b\u0002\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010>J/\u0010@\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0014H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bJ\u0010FJ3\u0010N\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u00062\u0012\u0010M\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010L\"\u00020\u0001H\u0002¢\u0006\u0004\bN\u0010OJ\u0019\u0010P\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bP\u0010QJ\u001d\u0010S\u001a\u00020\u00062\f\u0010R\u001a\b\u0012\u0004\u0012\u00020&0%H$¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0006H$¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0006H$¢\u0006\u0004\bW\u0010VJ\u000f\u0010X\u001a\u00020\u0014H$¢\u0006\u0004\bX\u0010YJ/\u0010^\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010[\u001a\u00020Z2\u0006\u0010]\u001a\u00020\\H$¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0018H\u0014¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0014H\u0014¢\u0006\u0004\bb\u0010YJ\u000f\u0010c\u001a\u00020\u0006H\u0014¢\u0006\u0004\bc\u0010VJ\u000f\u0010d\u001a\u00020\u0014H$¢\u0006\u0004\bd\u0010YJ\u001f\u0010f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020\u0014H\u0016¢\u0006\u0004\bf\u0010gJ\u001f\u0010h\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020\u0014H\u0016¢\u0006\u0004\bh\u0010gJ\u000f\u0010i\u001a\u00020\u0004H\u0014¢\u0006\u0004\bi\u0010\u0003J=\u0010k\u001a\u00020\u00182\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00120%2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\bk\u0010lJM\u0010q\u001a\u00020\u00042\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00120%2\u0016\u0010o\u001a\u0012\u0012\u0004\u0012\u00020\u00140mj\b\u0012\u0004\u0012\u00020\u0014`n2\u0016\u0010p\u001a\u0012\u0012\u0004\u0012\u00020\u00140mj\b\u0012\u0004\u0012\u00020\u0014`nH\u0014¢\u0006\u0004\bq\u0010rJ\u001f\u0010s\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0014¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u0018H\u0014¢\u0006\u0004\bu\u0010aR\u001a\u0010{\u001a\u00020v8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b|\u0010}\u001a\u0004\b~\u0010Y\"\u0004\b\u007f\u0010DR\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010}R%\u0010\u008a\u0001\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b#\u0010}\u001a\u0005\b\u0088\u0001\u0010Y\"\u0005\b\u0089\u0001\u0010DR&\u0010\u008e\u0001\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010}\u001a\u0005\b\u008c\u0001\u0010Y\"\u0005\b\u008d\u0001\u0010DR\u0019\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010}R%\u0010\u0092\u0001\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\bC\u0010}\u001a\u0005\b\u0090\u0001\u0010Y\"\u0005\b\u0091\u0001\u0010DR\u0019\u0010\u0095\u0001\u001a\u00030\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bq\u0010\u0094\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010hR\u0017\u0010\u0098\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0018\u0010\u009a\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010\n¨\u0006\u009b\u0001"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", "", "<init>", "()V", "", "H", "", "msgId", "Lcom/heytap/health/watchface/provider/nfc/ShareDataReq;", "sendDataReq", "I", "(ILcom/heytap/health/watchface/provider/nfc/ShareDataReq;)V", "screenWidth", "screenHeight", "Lcom/oplus/aiunit/vision/tsc;", "packResult", CmcdData.STREAM_TYPE_LIVE, "(IIILcom/oplus/aiunit/vision/tsc;)V", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "imageItem", "", "baseCachePath", "", "cropPreviewScale", "", "isSupportLivePhoto", "N", "(Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;IILjava/lang/String;FZ)Z", UserInfo.SEX_OTHER, "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "Lcom/heytap/health/watchface/provider/nfc/CheckNfcReq;", "checkNfcReq", "e", "(Lcom/heytap/health/rpc/RpcMsg;Lcom/heytap/health/watchface/provider/nfc/CheckNfcReq;)Z", "f", "(Lcom/heytap/health/watchface/provider/nfc/CheckNfcReq;Lcom/heytap/health/rpc/RpcMsg;)V", "", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "watchFaceBeans", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Lcom/heytap/health/watchface/provider/nfc/CheckNfcReq;Lcom/heytap/health/rpc/RpcMsg;)V", IDeviceEvent.FLAG_MAC, "Lkotlin/Function2;", "Lcom/heytap/health/watch/watchface/proto/Proto$WfEntity;", "Lkotlin/ParameterName;", "name", "entity", "watchKey", "callback", "R", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "code", "process", "status", "isPrepare", "U", "(IIIIZ)V", "P", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "K", "(IILjava/lang/String;Ljava/lang/String;I)V", ExifInterface.LONGITUDE_EAST, ExifInterface.GPS_DIRECTION_TRUE, "(ILjava/lang/String;Ljava/lang/String;I)V", "cardId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "o", "(I)Ljava/lang/String;", "G", "(II)V", "resId", "u", "quantity", "", "formatArgs", "t", "(II[Ljava/lang/Object;)Ljava/lang/String;", "z", "(Ljava/lang/String;)Ljava/lang/String;", "watchFaces", "k", "(Ljava/util/List;)I", "B", "()I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.STREAMING_FORMAT_SS, "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/qsc;", "imageResult", "Lcom/oplus/aiunit/vision/ssc;", "env", "M", "(ILcom/heytap/health/watchface/provider/nfc/ShareDataReq;Lcom/oplus/aiunit/vision/qsc;Lcom/oplus/aiunit/vision/ssc;)Lcom/oplus/aiunit/vision/tsc;", "x", "()Z", "v", "n", TtmlNode.TAG_P, "data", "D", "(Lcom/heytap/health/rpc/RpcMsg;Ljava/lang/String;)V", "J", "C", "selectImageItems", "w", "(Ljava/util/List;IILjava/lang/String;F)Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "srcArray", "firstFrameSrcArray", "j", "(Ljava/util/List;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "S", "(II)Ljava/lang/String;", "y", "Lcom/oplus/aiunit/vision/xmp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/xmp;", "getMInstallManager", "()Lcom/oplus/aiunit/vision/xmp;", "mInstallManager", "b", "Ljava/lang/String;", "q", "setMCurrentMac", "mCurrentMac", "c", "Lcom/heytap/health/watchface/provider/nfc/ShareDataReq;", "mSendDataReq", "d", "Ljava/lang/Integer;", "mCurrentMsgId", "mCurrentTaskId", "r", "setMNfcPackageName", "mNfcPackageName", "g", "getMCurrentWatchKey", "setMCurrentWatchKey", "mCurrentWatchKey", "mLastFluidId", "getMApplyingDeepLink", "setMApplyingDeepLink", "mApplyingDeepLink", "Lcom/heytap/health/watchface/utils/WifiP2pHelper;", "Lcom/heytap/health/watchface/utils/WifiP2pHelper;", "mWifiP2pHelper", "", "mStartOutCardTimestamp", "mCurrentTaskPhotos", CmcdData.OBJECT_TYPE_MANIFEST, "mCurrentTaskLpCount", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseNfcShareAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseNfcShareAction.kt\ncom/heytap/health/watchface/provider/nfc/BaseNfcShareAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,760:1\n1563#2:761\n1634#2,2:762\n1636#2:765\n1788#2,4:766\n1740#2,3:770\n1869#2,2:773\n774#2:775\n865#2,2:776\n774#2:778\n865#2,2:779\n1563#2:781\n1634#2,3:782\n1#3:764\n*S KotlinDebug\n*F\n+ 1 BaseNfcShareAction.kt\ncom/heytap/health/watchface/provider/nfc/BaseNfcShareAction\n*L\n210#1:761\n210#1:762,2\n210#1:765\n230#1:766,4\n359#1:770,3\n425#1:773,2\n503#1:775\n503#1:776,2\n510#1:778\n510#1:779,2\n511#1:781\n511#1:782,3\n*E\n"})
/* loaded from: classes2.dex */
public abstract class BaseNfcShareAction {
    public static final int o = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final xmp mInstallManager;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String mCurrentMac;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public ShareDataReq mSendDataReq;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Integer mCurrentMsgId;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public String mCurrentTaskId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String mNfcPackageName;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public String mCurrentWatchKey;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public String mLastFluidId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public String mApplyingDeepLink;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public WifiP2pHelper mWifiP2pHelper;

    /* renamed from: k, reason: from kotlin metadata */
    public long mStartOutCardTimestamp;

    /* renamed from: l, reason: from kotlin metadata */
    public int mCurrentTaskPhotos;

    /* renamed from: m, reason: from kotlin metadata */
    public int mCurrentTaskLpCount;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public static final b<T> i = new b<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.a("BaseNfcShareAction", "report success");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public static final c<T> i = new c<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            hnp.g("BaseNfcShareAction", "report exception e " + e);
        }
    }

    public BaseNfcShareAction() {
        xmp xmpVarQ = xmp.Q();
        Intrinsics.checkNotNullExpressionValue(xmpVarQ, "get(...)");
        this.mInstallManager = xmpVarQ;
        this.mNfcPackageName = "";
        this.mCurrentWatchKey = "";
        this.mApplyingDeepLink = "";
        this.mWifiP2pHelper = new WifiP2pHelper();
        this.mCurrentTaskPhotos = 1;
    }

    public static /* synthetic */ void F(BaseNfcShareAction baseNfcShareAction, int i, int i2, String str, String str2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCheckResult");
        }
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        baseNfcShareAction.E(i, i2, str, str2, i3);
    }

    public static /* synthetic */ void L(BaseNfcShareAction baseNfcShareAction, int i, int i2, String str, String str2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onTaskFailed");
        }
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        baseNfcShareAction.K(i, i2, str, str2, i3);
    }

    public static final void Q(BaseNfcShareAction baseNfcShareAction, add it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = baseNfcShareAction.mCurrentMac;
        if (str != null) {
            UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
            if (boundDeviceInfoByMac != null) {
                BiEventUtil.INSTANCE.q(new xq5(boundDeviceInfoByMac.getFirmwareVersion(), boundDeviceInfoByMac.getModel(), boundDeviceInfoByMac.getDeviceSn(), boundDeviceInfoByMac.getMac(), boundDeviceInfoByMac.getSku()), baseNfcShareAction.mCurrentTaskPhotos, baseNfcShareAction.mCurrentTaskLpCount, baseNfcShareAction.mStartOutCardTimestamp, System.currentTimeMillis());
            } else {
                hnp.g("BaseNfcShareAction", "report exception not device info");
            }
        } else {
            hnp.g("BaseNfcShareAction", "report exception mac");
        }
        it.onNext(Boolean.TRUE);
        it.onComplete();
    }

    public static /* synthetic */ void V(BaseNfcShareAction baseNfcShareAction, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendTaskProcess");
        }
        if ((i5 & 16) != 0) {
            z = false;
        }
        baseNfcShareAction.U(i, i2, i3, i4, z);
    }

    public static final Unit g(BaseNfcShareAction baseNfcShareAction, CheckNfcReq checkNfcReq, RpcMsg rpcMsg, List entities, String watchKey) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(entities, "entities");
        Intrinsics.checkNotNullParameter(watchKey, "watchKey");
        baseNfcShareAction.mCurrentWatchKey = watchKey;
        ArrayList<Proto.WfEntity> arrayList = new ArrayList();
        for (Object obj : entities) {
            if (!((Proto.WfEntity) obj).getIsHidden()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (Proto.WfEntity wfEntity : arrayList) {
            BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
            baseWatchFaceBean.setWfPkgName(wfEntity.getWfPkgName());
            arrayList2.add(baseWatchFaceBean);
        }
        baseNfcShareAction.h(arrayList2, checkNfcReq, rpcMsg);
        return Unit.INSTANCE;
    }

    public static final void m(BaseNfcShareAction baseNfcShareAction, int i, int i2, WfStatusBean wfStatusBean) {
        hnp.d(baseNfcShareAction.p(), "onSendData resultCode " + i2 + " wfStatusBean " + wfStatusBean);
        if (i2 == WfInstallExceptionType.NORMAL.getValue()) {
            if (wfStatusBean != null) {
                V(baseNfcShareAction, i, i2, wfStatusBean.getProcess(), wfStatusBean.getStatus(), false, 16, null);
                return;
            } else {
                baseNfcShareAction.mWifiP2pHelper.b();
                return;
            }
        }
        String tips = WfInstallExceptionType.getTips(i2);
        String strU = baseNfcShareAction.u(R$string.watch_face_nfc_share_apply_failed_title);
        if (i2 == WfInstallExceptionType.EXCEPTION_LOW_POWER.getValue()) {
            strU = baseNfcShareAction.u(R$string.watch_face_nfc_share_watch_pool_power_tips_title);
            tips = baseNfcShareAction.u(R$string.watch_face_nfc_share_watch_pool_power_tips_content);
        } else if (i2 == WfInstallExceptionType.EXCEPTION_LOW_MEMORY.getValue()) {
            strU = baseNfcShareAction.u(R$string.watch_face_nfc_share_watch_pool_space_tips_title);
            tips = baseNfcShareAction.u(R$string.watch_face_nfc_share_watch_pool_space_tips_content);
        }
        String str = tips;
        Intrinsics.checkNotNull(str);
        L(baseNfcShareAction, i, i2, strU, str, 0, 16, null);
    }

    public abstract int A();

    public abstract int B();

    public void C() {
    }

    public void D(@NotNull RpcMsg msg, @NotNull String data) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            CheckNfcReq checkNfcReq = (CheckNfcReq) GsonUtil.a(data, CheckNfcReq.class);
            hnp.d(p(), "onCheckSupport checkNfcReq:" + checkNfcReq);
            O();
            this.mCurrentWatchKey = "";
            this.mLastFluidId = UUID.randomUUID().toString();
            this.mCurrentMac = lo4.managerApi.z(checkNfcReq.getDeviceId());
            long j = ep7.j(checkNfcReq.getUris().size());
            long jA = WifiP2pHelper.INSTANCE.a(j, y());
            long j2 = 30 + jA;
            hnp.d(p(), "onCheckNfcTouchCondition enable early p2p, estimateBytes=" + j + ", timeoutSec=" + jA + ", enableTimeoutWithOffsetSec=" + j2 + ", mac=" + d7b.a(this.mCurrentMac));
            this.mWifiP2pHelper.d(j2);
            Intrinsics.checkNotNull(checkNfcReq);
            if (e(msg, checkNfcReq)) {
                f(checkNfcReq, msg);
            } else {
                this.mWifiP2pHelper.b();
            }
        } catch (Exception e) {
            hnp.g(p(), "onCheckNfcTouchCondition exception: " + e);
            F(this, msg.getMsgId(), 8, u(R$string.watch_face_nfc_share_not_support_file_tips_title), u(R$string.watch_face_nfc_share_file_support_content), 0, 16, null);
        }
    }

    public final void E(int msgId, int code, String title, String content, int process) {
        hnp.a(p(), "onCheckResult msgId " + msgId + " code " + code);
        G(msgId, code);
        if (code != 0) {
            this.mWifiP2pHelper.b();
            T(process, title, content, code);
        }
    }

    public final void G(int msgId, int code) {
        btc.a.b(msgId, new CheckRspResult(code));
    }

    public final void H() {
        Integer num;
        this.mStartOutCardTimestamp = System.currentTimeMillis();
        if (this.mSendDataReq == null || (num = this.mCurrentMsgId) == null) {
            this.mWifiP2pHelper.b();
            return;
        }
        try {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            ShareDataReq shareDataReq = this.mSendDataReq;
            Intrinsics.checkNotNull(shareDataReq);
            I(iIntValue, shareDataReq);
        } catch (Exception e) {
            hnp.g(p(), "onSendWf exception: " + e);
            Integer num2 = this.mCurrentMsgId;
            Intrinsics.checkNotNull(num2);
            L(this, num2.intValue(), 8, u(R$string.watch_face_nfc_share_apply_failed_title), u(R$string.watch_face_nfc_share_file_support_content), 0, 16, null);
        }
    }

    public final void I(int msgId, ShareDataReq sendDataReq) {
        this.mInstallManager.F0(tkp.a(this.mCurrentMac).d1());
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            hnp.d(p(), "getCurrentDeviceInfo failed,and return.");
            this.mWifiP2pHelper.b();
            return;
        }
        U(msgId, 0, 0, 1, true);
        short widthPixel = userDeviceInfoH.getExtraInfo().getWidthPixel();
        short heightPixel = userDeviceInfoH.getExtraInfo().getHeightPixel();
        ufl uflVar = new ufl(tkp.a(userDeviceInfoH.getMac()).B5());
        String strN = uflVar.n();
        C();
        this.mCurrentTaskPhotos = sendDataReq.getUris().size();
        List<String> uris = sendDataReq.getUris();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(uris, 10));
        for (String str : uris) {
            ImageItem imageItem = new ImageItem();
            imageItem.mUriPath = str;
            arrayList.add(imageItem);
        }
        Intrinsics.checkNotNull(strN);
        if (!w(arrayList, widthPixel, heightPixel, strN, 1.0f)) {
            hnp.g(p(), "onSendWf some image resolve/crop failed, abort and notify.");
            L(this, msgId, 8, u(R$string.watch_face_nfc_share_not_support_file_tips_title), u(R$string.watch_face_nfc_share_file_support_content), 0, 16, null);
            return;
        }
        this.mNfcPackageName = s();
        int i = 0;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((ImageItem) it.next()).mIsLivePhoto && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        this.mCurrentTaskLpCount = i;
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        j(arrayList, arrayList2, arrayList3);
        NfcPackResult nfcPackResultM = M(msgId, sendDataReq, new NfcImageProcessResult(arrayList, arrayList2, arrayList3), new NfcPackEnv(widthPixel, heightPixel, uflVar, strN, this.mCurrentWatchKey));
        this.mApplyingDeepLink = nfcPackResultM.getDeepLink();
        l(widthPixel, heightPixel, msgId, nfcPackResultM);
        this.mWifiP2pHelper.g();
    }

    public void J(@NotNull RpcMsg msg, @NotNull String data) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(data, "data");
        this.mCurrentMsgId = Integer.valueOf(msg.getMsgId());
        this.mSendDataReq = (ShareDataReq) GsonUtil.a(data, ShareDataReq.class);
        hnp.d(p(), "onSendData sendDataReq:" + this.mSendDataReq);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.mCurrentTaskId = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        H();
    }

    public final void K(int msgId, int code, String title, String content, int process) {
        String str = this.mCurrentTaskId;
        if (str == null) {
            this.mWifiP2pHelper.b();
            return;
        }
        this.mWifiP2pHelper.b();
        btc.a.d(msgId, new ShareDataRsp(str, code, 0));
        T(process, title, content, code);
    }

    @NotNull
    public abstract NfcPackResult M(int msgId, @NotNull ShareDataReq sendDataReq, @NotNull NfcImageProcessResult imageResult, @NotNull NfcPackEnv env);

    public final boolean N(ImageItem imageItem, int screenWidth, int screenHeight, String baseCachePath, float cropPreviewScale, boolean isSupportLivePhoto) throws Throwable {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        String strC = e4o.c(contextA, imageItem.mUriPath, baseCachePath);
        if (strC == null || strC.length() == 0) {
            hnp.g(p(), "processOneImage resolveLocalPath failed, uri=" + imageItem.mUriPath);
            return false;
        }
        imageItem.mPath = strC;
        ClipImageView.CropParams cropParamsM = in1.m(strC, screenWidth, screenHeight);
        imageItem.mExtraParams = cropParamsM;
        if (cropParamsM == null) {
            return false;
        }
        Pair pairB = ixa.a.b(strC, baseCachePath, isSupportLivePhoto, cropParamsM.previewWidth, cropParamsM.previewHeight, cropParamsM.cropPreviewWidth, cropParamsM.cropPreviewHeight, cropParamsM.cropLeft, cropParamsM.cropTop, cropPreviewScale, (1024 & 1024) != 0 ? "" : null);
        hnp.a(p(), "processOneImage LivePhotoUtil.crop result " + pairB);
        if (pairB != null) {
            imageItem.mExtraParams.cropDone = true;
            imageItem.mCutPath = (String) pairB.getFirst();
            if (isSupportLivePhoto && !TextUtils.isEmpty((CharSequence) pairB.getSecond())) {
                imageItem.mIsLivePhoto = true;
                imageItem.mVideoPath = (String) pairB.getSecond();
            }
        }
        return true;
    }

    public final void O() {
        String str = this.mLastFluidId;
        if (str != null) {
            i(str);
        }
    }

    public final void P() {
        Intrinsics.checkNotNullExpressionValue(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.wb1
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                BaseNfcShareAction.Q(this.a, addVar);
            }
        }).D0(pz8.a()).h0(pz8.a()).b(b.i, c.i), "subscribe(...)");
    }

    public final void R(String mac, Function2<? super List<Proto.WfEntity>, ? super String, Unit> callback) {
        mop.a.l(mac, callback);
    }

    @NotNull
    public String S(int process, int status) {
        String str = this.mApplyingDeepLink;
        if (str != null && !StringsKt.isBlank(str)) {
            return this.mApplyingDeepLink;
        }
        String str2 = this.mNfcPackageName;
        if (str2 == null || str2.length() == 0) {
            return "healthap://app/path=415";
        }
        return "healthap://app/path=415?key_flexible_package_name=" + str2;
    }

    public final void T(int process, String title, String content, int code) {
        String str = this.mLastFluidId;
        if (str != null) {
            a.a.c(new WfFileTransInfo(str, -1, process, null, null, title, content, o(code), true, true, 24, null));
        }
    }

    public final void U(int msgId, int code, int process, int status, boolean isPrepare) {
        String strU;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        String str3;
        String str4 = this.mCurrentTaskId;
        if (str4 == null) {
            this.mWifiP2pHelper.b();
            return;
        }
        if (!isPrepare) {
            btc.a.d(msgId, new ShareDataRsp(str4, code, process));
        }
        String str5 = this.mLastFluidId;
        if (str5 == null) {
            this.mWifiP2pHelper.b();
            return;
        }
        boolean z3 = status == 7;
        if (z3) {
            this.mWifiP2pHelper.b();
            String strU2 = u(R$string.watch_face_nfc_share_applied_title);
            strU = u(R$string.watch_face_nfc_share_has_applied_title);
            QuickLinkNotifyHelper.a.m();
            P();
            z = false;
            i = 2;
            str = strU2;
        } else {
            String strU3 = u(R$string.watch_face_nfc_share_applying_title);
            strU = u(R$string.watch_face_nfc_share_apply_process_title) + process + "%";
            str = strU3;
            z = false;
            i = 1;
        }
        String strS = S(process, status);
        a aVar = a.a;
        String strU4 = u(R$string.watch_face_install_apply);
        String str6 = process + "%";
        if (isPrepare || z3) {
            z2 = true;
            str2 = str6;
            str3 = strU4;
        } else {
            z2 = z;
            str3 = strU4;
            str2 = str6;
        }
        aVar.c(new WfFileTransInfo(str5, i, process, str3, str2, strU, str, strS, z2, z3));
    }

    public final boolean e(RpcMsg msg, CheckNfcReq checkNfcReq) {
        if (TextUtils.isEmpty(this.mCurrentMac)) {
            hnp.g(p(), "onCheckSupport mac is null.");
            F(this, msg.getMsgId(), 2, u(R$string.watch_face_nfc_share_connect_watch_title), u(R$string.watch_face_nfc_share_connect_watch_content), 0, 16, null);
            return false;
        }
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isConnected(this.mCurrentMac)) {
            hnp.g(p(), "onCheckSupport is not connected.");
            F(this, msg.getMsgId(), 1, u(R$string.watch_face_nfc_share_connect_watch_title), u(R$string.watch_face_nfc_share_connect_watch_content), 0, 16, null);
            return false;
        }
        if (ip4Var.isStubModule()) {
            hnp.g(p(), "onCheckSupport is low power mode.");
            return false;
        }
        if (TextUtils.equals(checkNfcReq.getPackageName(), OpenApiConstants.GALLERY_PACKAGE_NAME)) {
            return true;
        }
        hnp.g(p(), "onCheckSupport not support task pkg:" + checkNfcReq.getPackageName());
        F(this, msg.getMsgId(), 7, u(R$string.watch_face_nfc_share_not_target_page_title), u(R$string.watch_face_nfc_share_not_target_page_content), 0, 16, null);
        return false;
    }

    public final void f(final CheckNfcReq checkNfcReq, final RpcMsg msg) throws Resources.NotFoundException {
        List<BaseWatchFaceBean> listK;
        hnp.a(p(), "checkWfConditions " + checkNfcReq);
        if (checkNfcReq.getUris().isEmpty()) {
            hnp.g(p(), "checkWfCondition share photos is empty.");
            this.mWifiP2pHelper.b();
            return;
        }
        if (!ep7.a.l(checkNfcReq.getUris())) {
            hnp.g(p(), "checkWfCondition exist not support file.");
            F(this, msg.getMsgId(), 8, u(R$string.watch_face_nfc_share_not_support_file_tips_title), u(R$string.watch_face_nfc_share_file_support_content), 0, 16, null);
            this.mWifiP2pHelper.b();
            return;
        }
        u51 u51VarK = onp.l().k(this.mCurrentMac);
        if (u51VarK == null || (listK = u51VarK.k()) == null) {
            String str = this.mCurrentMac;
            Intrinsics.checkNotNull(str);
            R(str, new Function2() { // from class: com.oplus.aiunit.vision.ub1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BaseNfcShareAction.g(this.i, checkNfcReq, msg, (List) obj, (String) obj2);
                }
            });
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (!((BaseWatchFaceBean) obj).isHidden()) {
                arrayList.add(obj);
            }
        }
        hnp.a(p(), "get cache list data " + arrayList);
        String secretKey = u51VarK.h().getSecretKey();
        Intrinsics.checkNotNullExpressionValue(secretKey, "getSecretKey(...)");
        this.mCurrentWatchKey = secretKey;
        h(arrayList, checkNfcReq, msg);
    }

    public final void h(List<? extends BaseWatchFaceBean> watchFaceBeans, CheckNfcReq checkNfcReq, RpcMsg msg) throws Resources.NotFoundException {
        int i;
        String strT;
        hnp.a(p(), "checkWfLimits " + watchFaceBeans);
        if (k(watchFaceBeans) >= B()) {
            i = 5;
        } else {
            i = checkNfcReq.getUris().size() > A() ? 6 : 0;
        }
        int msgId = msg.getMsgId();
        String strU = u(i == 5 ? R$string.watch_face_nfc_share_wf_over_tips_title : R$string.watch_face_nfc_share_photo_over_tips_title);
        if (i == 5) {
            strT = u(R$string.watch_face_nfc_share_album_max_limit_content);
        } else {
            int iA = A();
            strT = t(R$plurals.watch_face_nfc_share_photo_max_limit_content, iA, Integer.valueOf(iA));
        }
        F(this, msgId, i, strU, strT, 0, 16, null);
    }

    public final void i(String cardId) {
        a.a.a(cardId);
    }

    public void j(@NotNull List<? extends ImageItem> selectImageItems, @NotNull ArrayList<String> srcArray, @NotNull ArrayList<String> firstFrameSrcArray) {
        Intrinsics.checkNotNullParameter(selectImageItems, "selectImageItems");
        Intrinsics.checkNotNullParameter(srcArray, "srcArray");
        Intrinsics.checkNotNullParameter(firstFrameSrcArray, "firstFrameSrcArray");
        for (ImageItem imageItem : selectImageItems) {
            hnp.a(p(), "selectedSource imageItem " + imageItem);
            if (TextUtils.isEmpty(imageItem.mCutPath)) {
                srcArray.add(!TextUtils.isEmpty(imageItem.mVideoPath) ? imageItem.mVideoPath : imageItem.mPath);
                firstFrameSrcArray.add(imageItem.mPath);
            } else {
                srcArray.add(imageItem.mIsLivePhoto ? imageItem.mVideoPath : imageItem.mCutPath);
                firstFrameSrcArray.add(imageItem.mCutPath);
            }
        }
    }

    public abstract int k(@NotNull List<? extends BaseWatchFaceBean> watchFaces);

    public final void l(int screenWidth, int screenHeight, final int msgId, NfcPackResult packResult) {
        WfDownloadInfoBean wfDownloadInfoBean = new WfDownloadInfoBean(packResult.getWfUniqueId(), packResult.getWfVersion(), packResult.getOutResPath(), 0, packResult.getFileSize());
        wfDownloadInfoBean.setPayStatus(2);
        wfDownloadInfoBean.setWatchKey(this.mCurrentWatchKey);
        wfDownloadInfoBean.setLocalModified(true);
        wfDownloadInfoBean.setSource(1);
        wfDownloadInfoBean.setScreenInfo(new WfDownloadInfoBean.a(screenWidth, screenHeight));
        wfDownloadInfoBean.setLocalCreationV2(true);
        wfDownloadInfoBean.setCreationType(n());
        wfDownloadInfoBean.setPreviewUrl(packResult.getPreviewPath());
        wfDownloadInfoBean.setWfName(jf8.a().getString(R$string.watch_face_template_wf_name));
        wfDownloadInfoBean.setPackageName(packResult.getPackageName());
        hnp.d(p(), "enqueue download info, uniqueId=" + wfDownloadInfoBean.getUniqueId() + ", source=" + wfDownloadInfoBean.getSource() + ", watchKey=" + z(wfDownloadInfoBean.getWatchKey()));
        com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a aVar = com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a.a;
        String wfUniqueId = packResult.getWfUniqueId();
        String str = this.mCurrentMac;
        Intrinsics.checkNotNull(str);
        aVar.k(new Task(wfUniqueId, str, wfDownloadInfoBean, packResult.getInstallTaskEventHandler(), null, 16, null), new xmp.c() { // from class: com.oplus.aiunit.vision.vb1
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                BaseNfcShareAction.m(this.i, msgId, i, wfStatusBean);
            }
        });
    }

    public int n() {
        return 9;
    }

    public final String o(int code) {
        return (code == 1 || code == 2) ? "healthap://app/path=100?tab=3" : code != 5 ? code != 7 ? "" : "pantaconnect://share/touch?carousel_page_index=4" : v();
    }

    @NotNull
    public abstract String p();

    @Nullable
    /* renamed from: q, reason: from getter */
    public final String getMCurrentMac() {
        return this.mCurrentMac;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getMNfcPackageName() {
        return this.mNfcPackageName;
    }

    @NotNull
    public abstract String s();

    public final String t(int resId, int quantity, Object... formatArgs) throws Resources.NotFoundException {
        String quantityString = jf8.a().getResources().getQuantityString(resId, quantity, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public final String u(int resId) {
        String string = jf8.a().getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public String v() {
        return "healthap://app/path=430";
    }

    public final boolean w(@NotNull List<? extends ImageItem> selectImageItems, int screenWidth, int screenHeight, @NotNull String baseCachePath, float cropPreviewScale) {
        Intrinsics.checkNotNullParameter(selectImageItems, "selectImageItems");
        Intrinsics.checkNotNullParameter(baseCachePath, "baseCachePath");
        Iterable iterable = (Iterable) BuildersKt__BuildersKt.runBlocking$default(null, new BaseNfcShareAction$handleSelectedImage$1(selectImageItems, CoroutineDispatcher.limitedParallelism$default(Dispatchers.getDefault(), 4, null, 2, null), this, screenWidth, screenHeight, baseCachePath, cropPreviewScale, x() && tkp.a(this.mCurrentMac).E2() && xio.a.b(), null), 1, null);
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!((Boolean) it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public boolean x() {
        return true;
    }

    public boolean y() {
        return true;
    }

    public final String z(String watchKey) {
        if (watchKey == null || watchKey.length() == 0) {
            return "";
        }
        String strTake = StringsKt.take(watchKey, 5);
        if (watchKey.length() <= 5) {
            return strTake;
        }
        return strTake + "***";
    }
}
