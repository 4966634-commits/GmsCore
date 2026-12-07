package com.heytap.health.processor.cloundaccess.reponse;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class ProductCategoryRsp {
    public List<ProductCategory> modelsList;

    @Keep
    public static class Product {
        public String deviceName;
        public int deviceType;
        public List<ImageList> imageList;
        public String imageUrl;
        public String keyword;
        public String model;
        public String slogan;
        public String thirdPartyModel;

        @Keep
        public static class ImageList {
            public String imageTypeCode;
            public String imageUrl;
        }
    }

    @Keep
    public static class ProductCategory {
        public String deviceTypeName;
        public List<Product> modelList;
    }
}
