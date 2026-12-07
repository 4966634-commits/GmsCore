package com.heytap.health.device.tab.watchface;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.DeviceWatchFaceItem;
import com.heytap.health.device.tab.watchface.a;
import com.heytap.health.device_settings.impl.R$color;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.ui.widget.CircleImageView;
import com.heytap.health.watchface.WatchFaceApi;
import com.oplus.aiunit.vision.ato;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hxg;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.utn;
import com.oplus.aiunit.vision.vji;
import com.oplus.aiunit.vision.zji;
import java.io.File;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class WatchFaceAdapter extends RecyclerView.Adapter<WatchFaceItemHolder> {
    public List<c> j;
    public UserDeviceInfo o;
    public final int k = jf8.a().getColor(R$color.device_settings_watch_face_border);
    public final int m = 0;
    public int l = oth.a(BaseApplication.a(), 2.0f);
    public int n = oth.a(BaseApplication.a(), 1.0f);
    public final WatchFaceApi i = (WatchFaceApi) u1.c().a("/watch_face/getCurrentPreview").navigation();

    public class WatchFaceItemHolder extends RecyclerView.ViewHolder {
        public final CircleImageView i;

        public WatchFaceItemHolder(@NonNull View view) {
            super(view);
            CircleImageView circleImageView = (CircleImageView) view.findViewById(R$id.iv_watchface_view);
            this.i = circleImageView;
            circleImageView.setBorderColor(WatchFaceAdapter.this.k);
            circleImageView.setInterBorderColor(0);
            circleImageView.setBorderWidth(WatchFaceAdapter.this.l);
            circleImageView.setInterBorderWidth(WatchFaceAdapter.this.n);
            circleImageView.setForceDarkAllowed(false);
        }
    }

    public class a extends vji<Bitmap> {
        public final /* synthetic */ CircleImageView l;
        public final /* synthetic */ String m;
        public final /* synthetic */ int n;

        public a(CircleImageView circleImageView, String str, int i) {
            this.l = circleImageView;
            this.m = str;
            this.n = i;
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) {
            if (this.l.getTag() == null || "url_more".equals(this.l.getTag()) || !Objects.equals(this.m, this.l.getTag())) {
                return;
            }
            this.l.setBorderWidth(WatchFaceAdapter.this.l);
            this.l.setInterBorderWidth(WatchFaceAdapter.this.n);
            this.l.setBorderColor(WatchFaceAdapter.this.k);
            CircleImageView circleImageView = this.l;
            circleImageView.setImageBitmap(WatchFaceAdapter.this.z(bitmap, circleImageView, this.n));
        }
    }

    public WatchFaceAdapter(UserDeviceInfo userDeviceInfo, List<c> list) {
        this.o = userDeviceInfo;
        this.j = list;
    }

    public static int u(Context context, float f, int i, int i2) {
        if (i <= 0) {
            return 0;
        }
        return Math.round((((oth.a(context, f) - ((oth.a(context, 2.0f) + oth.a(context, 1.0f)) * 2)) * 1.0f) / i) * i2);
    }

    public boolean A(List<c> list) {
        if (Objects.equals(this.j, list)) {
            gp4.a("WatchFaceAdapter", "notifyDataSetChanged mFaceUrls.equals(urls)");
            return false;
        }
        gp4.a("WatchFaceAdapter", "notifyDataSetChanged face old:" + this.j.toString());
        gp4.a("WatchFaceAdapter", "notifyDataSetChanged face new:" + list.toString());
        List<c> list2 = this.j;
        if (list2 != list) {
            list2.clear();
            this.j.addAll(list);
        }
        notifyDataSetChanged();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull WatchFaceItemHolder watchFaceItemHolder, int i) {
        String strB;
        String strE;
        float fA;
        Context context = watchFaceItemHolder.itemView.getContext();
        c cVar = this.j.get(i);
        int iC = cVar.c();
        float fD = cVar.d();
        zji zjiVarE = cVar.e();
        a.C0341a c0341aA = cVar.a();
        if (c0341aA != null) {
            strB = c0341aA.a();
            strE = c0341aA.b();
        } else if (zjiVarE != null) {
            strB = zjiVarE.a();
            strE = zjiVarE.e();
        } else {
            strB = cVar.b();
            strE = "";
        }
        Pair<Float, Float> pairV = v();
        float fFloatValue = ((Float) pairV.first).floatValue();
        float fFloatValue2 = ((Float) pairV.second).floatValue();
        float fA2 = oth.a(context, fFloatValue);
        if (fD != 0.0f) {
            int i2 = this.l;
            int i3 = this.n;
            fA = (((fA2 - (i2 * 2)) - (i3 * 2)) / fD) + (i2 * 2) + (i3 * 2);
        } else {
            fA = oth.a(context, fFloatValue2);
        }
        boolean zEquals = "url_more".equals(strB);
        if (!w() && (zEquals || TextUtils.isEmpty(strB))) {
            iC = (int) (iC + (this.l / 2.0f) + this.n);
        }
        CircleImageView circleImageView = watchFaceItemHolder.i;
        ViewGroup.LayoutParams layoutParams = circleImageView.getLayoutParams();
        layoutParams.width = (int) fA2;
        layoutParams.height = (int) fA;
        circleImageView.setBorderWidth(0);
        circleImageView.setInterBorderWidth(0);
        circleImageView.setTag(strB);
        if (zEquals) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (w()) {
                gradientDrawable.setShape(1);
            } else {
                gradientDrawable.setShape(0);
            }
            gradientDrawable.setCornerRadius(iC);
            gradientDrawable.setStroke(6, ContextCompat.getColor(context, R$color.device_settings_watchface_add), 12.0f, 12.0f);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, ContextCompat.getDrawable(context, R$drawable.device_settings_watchface_add)});
            layerDrawable.setLayerGravity(1, 17);
            layerDrawable.setLayerWidth(1, oth.a(context, 24.0f));
            layerDrawable.setLayerHeight(1, oth.a(context, 24.0f));
            circleImageView.d();
            circleImageView.setBackground(layerDrawable);
        } else {
            if (w()) {
                circleImageView.setType(0);
            } else {
                circleImageView.setRoundRadius(iC);
                circleImageView.setType(1);
            }
            circleImageView.setBackground(null);
            circleImageView.setImageDrawable(new ColorDrawable(ContextCompat.getColor(context, R$color.device_settings_enreance_bg)));
            y(context, strB, circleImageView, iC);
        }
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        u1o.n(DeviceTabAdapterController.INSTANCE.a(this.o), 3, strE, 2, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public WatchFaceItemHolder onCreateViewHolder(@NonNull final ViewGroup viewGroup, int i) {
        final WatchFaceItemHolder watchFaceItemHolder = new WatchFaceItemHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.device_settings_viewholder_item_watchface, viewGroup, false));
        watchFaceItemHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zso
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.x(watchFaceItemHolder, viewGroup, view);
            }
        });
        return watchFaceItemHolder;
    }

    public void D(@NotNull UserDeviceInfo userDeviceInfo) {
        this.o = userDeviceInfo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.j.size();
    }

    public final Pair<Float, Float> v() {
        UserDeviceInfo userDeviceInfo = this.o;
        return DeviceWatchFaceItem.INSTANCE.h(userDeviceInfo == null ? "" : userDeviceInfo.getModel());
    }

    public final boolean w() {
        UserDeviceInfo userDeviceInfo = this.o;
        return ((Boolean) ur5.e(userDeviceInfo == null ? "" : userDeviceInfo.getModel()).a(new ato())).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void x(WatchFaceItemHolder watchFaceItemHolder, ViewGroup viewGroup, View view) {
        String strB;
        String strE;
        String str;
        String strB2;
        gp4.a("WatchFaceAdapter", "watchface item click:" + this.o);
        if (this.o == null) {
            return;
        }
        int layoutPosition = watchFaceItemHolder.getLayoutPosition();
        c cVar = this.j.get(layoutPosition);
        zji zjiVarE = cVar.e();
        a.C0341a c0341aA = cVar.a();
        if (zjiVarE != null) {
            strB2 = zjiVarE.e();
            strB = zjiVarE.a();
            strE = zjiVarE.e();
        } else {
            if (c0341aA == null) {
                strB = cVar.b();
                strE = "";
                str = strE;
                if (TextUtils.isEmpty(strB)) {
                    int i = "url_more".equals(strB) ? 1 : 2;
                    if (!TextUtils.isEmpty(strE)) {
                        u1o.e(DeviceTabAdapterController.INSTANCE.a(this.o), 3, strE, 2, layoutPosition);
                    }
                    this.i.C2((AppCompatActivity) viewGroup.getContext(), this.o.getMac(), this.o.getBleMac(), this.o.getConnectionState(), i, str);
                    return;
                }
                return;
            }
            strB2 = c0341aA.b();
            String strA = c0341aA.a();
            String strB3 = c0341aA.b();
            strB = strA;
            strE = strB3;
        }
        str = strB2;
        if (TextUtils.isEmpty(strB)) {
        }
    }

    public final void y(Context context, String str, CircleImageView circleImageView, int i) {
        a aVar = new a(circleImageView, str, i);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        File file = new File(str);
        if (!file.isFile()) {
            if8.f(context, str, R$drawable.device_settings_device_bg, aVar);
            return;
        }
        hxg<Bitmap> hxgVarE = com.bumptech.glide.a.t(context).e();
        int i2 = R$drawable.device_settings_device_bg;
        hxgVarE.d0(i2).j(i2).N0(file).m0(if8.j(file)).g().F0(aVar);
    }

    public final Bitmap z(Bitmap bitmap, CircleImageView circleImageView, int i) {
        if (!w()) {
            float f = circleImageView.getLayoutParams().width - ((this.l + this.n) * 2.0f);
            if (f > 0.0f) {
                float width = (i * bitmap.getWidth()) / f;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
                Paint paint = new Paint(1);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                canvas.drawRoundRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), width, width, paint);
                return bitmapCreateBitmap;
            }
        }
        return bitmap;
    }
}
