package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.format.DateUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/l32;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Landroid/net/Uri;", "img", "Ljava/io/File;", "file", "", "name", "", "time", "", "selectMode", "isSelected", "<init>", "(Landroid/net/Uri;Ljava/io/File;Ljava/lang/String;JZZ)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "j", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/io/File;", "k", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "J", "getTime", "()J", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "c", "()Z", "e", "(Z)V", "n", "d", "f", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class l32 extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final Uri img;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final File file;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: l, reason: from kotlin metadata */
    public final long time;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean selectMode;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isSelected;

    public /* synthetic */ l32(Uri uri, File file, String str, long j, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, file, str, j, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Uri getImg() {
        return this.img;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.settings.R$layout.settings_wearos_item_bugreport;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSelectMode() {
        return this.selectMode;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void e(boolean z) {
        this.selectMode = z;
    }

    public final void f(boolean z) {
        this.isSelected = z;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) holder.getView(com.heytap.health.settings.R$id.bgr_img);
        Uri uri = this.img;
        if (uri != null) {
            cOUIRoundImageView.setImageDrawable(Drawable.createFromPath(uri.getPath()));
        } else {
            cOUIRoundImageView.setImageResource(com.heytap.health.settings.R$drawable.settings_bgr_placeholder);
        }
        holder.setText(com.heytap.health.settings.R$id.bgr_title, this.name).setText(com.heytap.health.settings.R$id.bgr_time, DateUtils.formatDateTime(jf8.a(), this.time, 21));
        int i = com.heytap.health.settings.R$id.bgr_cb;
        ((COUICheckBox) holder.getView(i)).setChecked(this.isSelected);
        if (this.selectMode) {
            holder.visibleViews(i).goneViews(com.heytap.health.settings.R$id.bgr_share);
        } else {
            holder.visibleViews(com.heytap.health.settings.R$id.bgr_share).goneViews(i);
        }
    }

    public l32(@Nullable Uri uri, @NotNull File file, @NotNull String name, long j, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(name, "name");
        this.img = uri;
        this.file = file;
        this.name = name;
        this.time = j;
        this.selectMode = z;
        this.isSelected = z2;
    }
}
