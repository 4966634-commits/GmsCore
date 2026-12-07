package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;

/* loaded from: classes10.dex */
public class cao {
    public static final String a = "cao";

    public static boolean a(MedalListBean medalListBean) {
        return medalListBean.getGetResult() == 0 && medalListBean.getStatus() == 1;
    }

    public static boolean b(MedalListBean medalListBean) {
        return medalListBean.getStatus() == 1;
    }

    public static MedalUploadBean c(MedalListBean medalListBean, String str, int i) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(medalListBean.getCode());
        medalUploadBean.setAcquisitionDate(System.currentTimeMillis());
        medalUploadBean.setGetResult(i);
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(0);
        medalUploadBean.setRemark(str);
        if (i == 0) {
            medalListBean.setRemark(str);
            medalListBean.setAcquisitionDate(System.currentTimeMillis());
            return medalUploadBean;
        }
        if (i == 1) {
            medalListBean.setAcquisitionDate(System.currentTimeMillis());
            medalListBean.setRemark(str);
            medalListBean.setGetResult(i);
        }
        return medalUploadBean;
    }

    public static int d(long j) {
        return (int) (((System.currentTimeMillis() - j) / 1000) / 86400);
    }

    public static int e(String str) {
        try {
            return Integer.parseInt(str.substring(str.lastIndexOf("_") + 1));
        } catch (NumberFormatException e) {
            f2b.g(a, e.toString());
            return Integer.MAX_VALUE;
        } catch (RuntimeException e2) {
            f2b.g(a, e2.toString());
            return Integer.MAX_VALUE;
        }
    }

    public static MedalUploadBean f(MedalListBean medalListBean, long j, int i, int i2) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(medalListBean.getCode());
        medalUploadBean.setAcquisitionDate(System.currentTimeMillis());
        medalUploadBean.setGetResult(i);
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(i2);
        medalUploadBean.setRemark(String.valueOf(j));
        medalUploadBean.setRecordDuration(medalListBean.getRecordDuration());
        medalUploadBean.setBreakRecordTimes(medalListBean.getBreakRecordTimes());
        medalListBean.setAcquisitionDate(System.currentTimeMillis());
        medalListBean.setRemark(String.valueOf(j));
        medalListBean.setGetResult(i);
        medalListBean.setFlag(i2);
        return medalUploadBean;
    }

    public static MedalUploadBean g(MedalListBean medalListBean, String str, int i, int i2) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(medalListBean.getCode());
        medalUploadBean.setAcquisitionDate(System.currentTimeMillis());
        medalUploadBean.setGetResult(i);
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(i2);
        medalUploadBean.setRemark(String.valueOf(str));
        medalListBean.setAcquisitionDate(System.currentTimeMillis());
        medalListBean.setRemark(String.valueOf(str));
        medalListBean.setGetResult(i);
        medalListBean.setFlag(i2);
        return medalUploadBean;
    }

    public static MedalUploadBean h(MedalListBean medalListBean, long j, int i, int i2) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(medalListBean.getCode());
        medalUploadBean.setAcquisitionDate(medalListBean.getAcquisitionDate());
        medalUploadBean.setGetResult(i);
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(i2);
        medalUploadBean.setRemark(String.valueOf(j));
        medalListBean.setRemark(String.valueOf(j));
        medalListBean.setGetResult(i);
        medalListBean.setFlag(i2);
        return medalUploadBean;
    }

    public static MedalUploadBean i(MedalListBean medalListBean) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(medalListBean.getCode());
        medalUploadBean.setAcquisitionDate(medalListBean.getAcquisitionDate());
        medalUploadBean.setGetResult(medalListBean.getGetResult());
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(medalListBean.getFlag());
        medalUploadBean.setRemark(String.valueOf(medalListBean.getRemark()));
        medalUploadBean.setRecordDuration(medalListBean.getRecordDuration());
        medalUploadBean.setBreakRecordTimes(medalListBean.getBreakRecordTimes());
        return medalUploadBean;
    }

    public static MedalUploadBean j(MedalListBean medalListBean, float f, int i) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(medalListBean.getCode());
        medalUploadBean.setAcquisitionDate(System.currentTimeMillis());
        medalUploadBean.setGetResult(i);
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(0);
        medalUploadBean.setRemark(String.valueOf(f));
        if (i == 0) {
            medalListBean.setRemark(String.valueOf(f));
            return medalUploadBean;
        }
        if (i == 1) {
            medalListBean.setAcquisitionDate(System.currentTimeMillis());
            medalListBean.setRemark(String.valueOf(f));
            medalListBean.setGetResult(i);
        }
        return medalUploadBean;
    }

    public static boolean k(MedalListBean medalListBean) {
        return medalListBean.getDisplay() == 1 && medalListBean.getStatus() == 1 && medalListBean.getGetResult() == 1 && medalListBean.getAckStatus() == 0 && l(medalListBean);
    }

    public static boolean l(MedalListBean medalListBean) {
        return medalListBean.getCode().startsWith("cme_single_workmile") || medalListBean.getCode().startsWith("cme_single_runmile") || medalListBean.getCode().startsWith("cme_single_riding") || medalListBean.getCode().startsWith("cme_single_swimming") || medalListBean.getCode().startsWith("cme_day_act") || medalListBean.getCode().startsWith("cme_all_act") || medalListBean.getCode().startsWith("cme_run_speed");
    }

    public static boolean m(long j) {
        String strC = yfn.c(j);
        String strC2 = yfn.c(System.currentTimeMillis());
        if (strC.equals("")) {
            return true;
        }
        String strSubstring = strC.substring(0, 4);
        String strSubstring2 = strC.substring(5, 7);
        String strSubstring3 = strC.substring(8, 10);
        String strSubstring4 = strC2.substring(0, 4);
        String strSubstring5 = strC2.substring(5, 7);
        String strSubstring6 = strC2.substring(8, 10);
        return xmb.e(strSubstring4) > xmb.e(strSubstring) || xmb.e(strSubstring5) > xmb.e(strSubstring2) || xmb.e(strSubstring6) > xmb.e(strSubstring3);
    }

    public static boolean n(String str) {
        return (str == null || str.equals("0") || !str.contains("-")) ? false : true;
    }
}
