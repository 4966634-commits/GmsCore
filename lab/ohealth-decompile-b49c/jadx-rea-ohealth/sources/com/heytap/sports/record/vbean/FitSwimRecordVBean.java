package com.heytap.sports.record.vbean;

import android.annotation.SuppressLint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.R$color;
import com.heytap.health.sport.R$layout;
import com.heytap.health.sport.R$string;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.seh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xt7;
import java.util.List;

/* loaded from: classes7.dex */
public class FitSwimRecordVBean extends JViewBean implements Parcelable {
    public static final Parcelable.Creator<FitSwimRecordVBean> CREATOR = new a();
    public int abnormalTrack;
    public int avgHeartRate;
    public String biEventId;
    public String courseId;
    public String deviceType;
    public List<Integer> hrZone;
    public Object image;
    public String lapDetail;
    public List<TimeStampedData> lstHeartRates;
    public String name;
    public String planId;
    public String recordId;
    public int speed;
    public long trainFinishTime;
    public long trainStartTime;
    public int trainedCalorie;
    public int trainedDuration;

    public class a implements Parcelable.Creator<FitSwimRecordVBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FitSwimRecordVBean createFromParcel(Parcel parcel) {
            return new FitSwimRecordVBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FitSwimRecordVBean[] newArray(int i) {
            return new FitSwimRecordVBean[i];
        }
    }

    public FitSwimRecordVBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$0(View view, Object obj) throws Throwable {
        if (TextUtils.isEmpty(this.recordId)) {
            iha.a("onBindViewHolder：数据异常 ");
            return;
        }
        if (!TextUtils.isEmpty(this.biEventId)) {
            dxg.f(this.biEventId);
        }
        SportRecord sportRecord = new SportRecord();
        sportRecord.setClientDataId(this.recordId);
        sportRecord.setTrackType(7);
        sportRecord.setStartTime(this.trainStartTime);
        sportRecord.setEndTime(this.trainFinishTime);
        sportRecord.setDeviceType(this.deviceType);
        u1.c().a("/sports/RecordDetailsActivity").withParcelable("EXTRA_KEY_RECORD_SPORT", sportRecord).navigation(xt7.h(view), 7);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.item_his_fit_course_record;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    @SuppressLint({"CheckResult"})
    public void onBindViewHolder(JViewHolder jViewHolder, int i, @Nullable List<Object> list, @Nullable OnViewClickListener onViewClickListener) {
        Object obj = this.image;
        if (obj instanceof Integer) {
            Drawable drawable = jViewHolder.itemView.getContext().getDrawable(((Integer) this.image).intValue());
            if (drawable instanceof VectorDrawable) {
                drawable.setColorFilter(ViewCompat.MEASURED_STATE_MASK, PorterDuff.Mode.SRC_ATOP);
            }
            ImageView imageView = (ImageView) jViewHolder.getView(R$id.fit_course_record_cover);
            imageView.setImageDrawable(drawable);
            imageView.setBackgroundResource(R$drawable.sports_record_icon_background);
        } else {
            qxn.i(jViewHolder, R$id.fit_course_record_cover, obj);
        }
        jViewHolder.setText(R$id.fit_course_record_title, this.name).setText(com.heytap.health.sport.R$id.fit_course_record_time, DateUtils.formatDateTime(xt7.i(), this.trainStartTime, 16));
        if (this.abnormalTrack == 1000) {
            int i2 = com.heytap.health.sport.R$id.repeat_record;
            TextView textView = (TextView) jViewHolder.visibleViews(i2).getView(i2);
            float fG = MultiStateLayout.g(2.3f);
            int iG = MultiStateLayout.g(0.7f);
            int i3 = R$color.black_50alpha;
            qxn.a(textView, fG, iG, xt7.b(i3), xt7.b(i3));
            textView.setText(R$string.sports_repeat_record);
        } else {
            jViewHolder.goneViews(com.heytap.health.sport.R$id.repeat_record);
        }
        if ("Watch".equals(this.deviceType)) {
            int i4 = com.heytap.health.sport.R$id.fit_record_icon_watch;
            jViewHolder.visibleViews(i4);
            jViewHolder.setImageResource(i4, com.heytap.health.sport.R$drawable.fit_record_icon_watch);
        } else if ("Band".equals(this.deviceType)) {
            int i5 = com.heytap.health.sport.R$id.fit_record_icon_watch;
            jViewHolder.visibleViews(i5);
            jViewHolder.setImageResource(i5, com.heytap.health.sport.R$drawable.fit_record_icon_band);
        } else {
            jViewHolder.goneViews(com.heytap.health.sport.R$id.fit_record_icon_watch);
        }
        onClick(jViewHolder.itemView);
    }

    @SuppressLint({"CheckResult"})
    public void onClick(final View view) {
        seh.b(view).d(new a04() { // from class: com.oplus.aiunit.vision.yu7
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.lambda$onClick$0(view, obj);
            }
        });
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.recordId);
        parcel.writeLong(this.trainStartTime);
        parcel.writeLong(this.trainFinishTime);
        parcel.writeInt(this.speed);
        parcel.writeString(this.name);
        parcel.writeString(this.courseId);
        parcel.writeString(this.planId);
        parcel.writeInt(this.trainedDuration);
        parcel.writeInt(this.trainedCalorie);
        parcel.writeString(this.lapDetail);
        parcel.writeInt(this.abnormalTrack);
        parcel.writeString(this.deviceType);
    }

    public FitSwimRecordVBean(Parcel parcel) {
        this.recordId = parcel.readString();
        this.trainStartTime = parcel.readLong();
        this.trainFinishTime = parcel.readLong();
        this.speed = parcel.readInt();
        this.name = parcel.readString();
        this.courseId = parcel.readString();
        this.planId = parcel.readString();
        this.trainedDuration = parcel.readInt();
        this.trainedCalorie = parcel.readInt();
        this.lapDetail = parcel.readString();
        this.abnormalTrack = parcel.readInt();
        this.deviceType = parcel.readString();
    }
}
