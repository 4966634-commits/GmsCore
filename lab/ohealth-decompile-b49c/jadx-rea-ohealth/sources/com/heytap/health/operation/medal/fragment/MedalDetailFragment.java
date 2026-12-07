package com.heytap.health.operation.medal.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.operation.R$drawable;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$string;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.xmb;
import com.oplus.aiunit.vision.xyg;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class MedalDetailFragment extends BaseFragment {
    public MedalListBean n;

    public static MedalDetailFragment m0(MedalListBean medalListBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("MedalDetailFragment", medalListBean);
        MedalDetailFragment medalDetailFragment = new MedalDetailFragment();
        medalDetailFragment.setArguments(bundle);
        return medalDetailFragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.operation_medal_details_play;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        MedalListBean medalListBean = (MedalListBean) getArguments().getSerializable("MedalDetailFragment");
        this.n = medalListBean;
        if (medalListBean == null) {
            f2b.v("MedalDetailFragment", "initView medal is null");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        RelativeLayout relativeLayout = (RelativeLayout) viewGroup.findViewById(R$id.mVideoView);
        TextView textView = (TextView) viewGroup.findViewById(R$id.medal_detail_name);
        TextView textView2 = (TextView) viewGroup.findViewById(R$id.medal_detail_context);
        TextView textView3 = (TextView) viewGroup.findViewById(R$id.medal_detail_time);
        ImageView imageView = (ImageView) viewGroup.findViewById(R$id.mImageView);
        textView.setText(this.n.getName());
        o0(textView2);
        xyg xygVar = new xyg();
        int i = R$drawable.operation_medal_bitmap;
        xyg xygVarJ = xygVar.d0(i).j(i);
        if (this.n.getGetResult() == 1) {
            textView3.setText(op9.d(this.n.getAcquisitionDate(), "yyyyMMMdd") + getResources().getString(R$string.operation_medal_get));
        } else if (this.n.getStatus() == 2) {
            textView3.setText(getResources().getString(R$string.operation_medal_offline));
        } else {
            textView3.setText(getResources().getString(R$string.operation_medal_no_get));
        }
        f2b.c("MedalDetailFragment", "VideoUrl---");
        if (!xmb.a("") || this.n.getGetResult() == 0) {
            relativeLayout.setVisibility(8);
            imageView.setVisibility(0);
            if (this.n.getGetResult() == 0) {
                m3a.i(this.i, this.n.getGrayImageUrl(), imageView, xygVarJ);
            } else {
                m3a.i(this.i, this.n.getImageUrl(), imageView, xygVarJ);
            }
        }
    }

    public final boolean l0(MedalListBean medalListBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cme_single_runmile");
        arrayList.add("cme_single_riding");
        arrayList.add("cme_single_swimming");
        arrayList.add("cme_single_runmile_21.0975");
        arrayList.add("cme_single_runmile_42.195");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (medalListBean.getCode().contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void n0(TextView textView) {
        String str;
        String content;
        if (this.n.getGetResult() == 0 && !TextUtils.isEmpty(this.n.getUnattainedContent())) {
            textView.setText(this.n.getUnattainedContent());
            return;
        }
        if (this.n.getCode().equals("sme_farthest_run") && this.n.getGetResult() == 1) {
            float fFloatValue = Float.valueOf(this.n.getRemark()).floatValue() / 1000.0f;
            if (this.n.getContent().contains("%s")) {
                content = this.n.getContent();
            } else {
                content = this.n.getContent() + ":%s公里";
            }
            textView.setText(String.format(content, String.valueOf(fFloatValue)));
            return;
        }
        textView.setText(this.n.getContent());
        if (TextUtils.isEmpty(this.n.getBreakRecordContent())) {
            return;
        }
        if (l0(this.n)) {
            if (this.n.getBreakRecordTimes() == 0) {
                textView.setText(String.format(this.n.getContent(), p0(this.n.getRecordDuration())));
                return;
            } else {
                textView.setText(String.format(this.n.getBreakRecordContent(), Integer.valueOf(this.n.getBreakRecordTimes()), p0(this.n.getRecordDuration())));
                return;
            }
        }
        if (this.n.getCode().equals("cme_all_act_3") || this.n.getCode().equals("cme_all_act_7")) {
            String remark = this.n.getRemark();
            textView.setText(this.n.getContent());
            if (remark == null || !remark.contains("_") || (str = remark.split("_")[1]) == null || Integer.parseInt(str) <= 1) {
                return;
            }
            textView.setText(String.format(this.n.getBreakRecordContent(), str));
        }
    }

    public final void o0(TextView textView) {
        try {
            n0(textView);
        } catch (Throwable th) {
            f2b.g("MedalDetailFragment", "showMedalDetailContent: " + th.getMessage());
            f2b.g("MedalDetailFragment", th.getMessage());
        }
    }

    public final String p0(long j) {
        long j2 = j / 3600;
        long j3 = j / 60;
        long j4 = j % 60;
        StringBuilder sb = new StringBuilder();
        if (j2 < 10) {
            sb.append("0");
        }
        sb.append(j2 + ":");
        if (j3 < 10) {
            sb.append("0");
        }
        sb.append(j3 + ":");
        if (j4 < 10) {
            sb.append("0");
        }
        sb.append(j4 + "");
        return sb.toString();
    }
}
