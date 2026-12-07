package com.oplus.aiunit.vision;

import android.net.Uri;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ=\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/rne;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "path", "<init>", "(Ljava/lang/String;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPicImg.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PicImg.kt\ncom/heytap/health/devicelog/img/PicImg\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,37:1\n200#2:38\n29#3:39\n*S KotlinDebug\n*F\n+ 1 PicImg.kt\ncom/heytap/health/devicelog/img/PicImg\n*L\n21#1:38\n29#1:39\n*E\n"})
/* loaded from: classes10.dex */
public final class rne extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final String path;

    /* JADX WARN: Multi-variable type inference failed */
    public rne() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        String str;
        if (oldData == null) {
            str = null;
        } else {
            if (!(oldData instanceof rne)) {
                oldData = null;
            }
            rne rneVar = (rne) oldData;
            if (rneVar != null) {
                str = rneVar.path;
            }
        }
        if (!(newData instanceof rne)) {
            newData = null;
        }
        rne rneVar2 = (rne) newData;
        return Intrinsics.areEqual(str, rneVar2 != null ? rneVar2.path : null);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.device_settings.impl.R$layout.setting_device_pic_device_item;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = this.path;
        if (str == null) {
            holder.setImageResource(com.heytap.health.device_settings.impl.R$id.iv_pic, com.heytap.health.device_settings.impl.R$drawable.device_img_add);
            holder.goneViews(com.heytap.health.device_settings.impl.R$id.iv_del);
        } else {
            ImageView imageView = (ImageView) holder.getView(com.heytap.health.device_settings.impl.R$id.iv_pic);
            holder.visibleViews(com.heytap.health.device_settings.impl.R$id.iv_del);
            imageView.setImageBitmap(ln1.g(Uri.parse(str)));
        }
    }

    public rne(@Nullable String str) {
        this.path = str;
    }

    public /* synthetic */ rne(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
