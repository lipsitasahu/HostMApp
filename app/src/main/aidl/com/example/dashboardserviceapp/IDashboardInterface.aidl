// IDashboardInterface.aidl
package com.example.dashboardserviceapp;

import com.example.dashboardserviceapp.ParcelableDashboardData;

interface IDashboardInterface {
     ParcelableDashboardData getDashboardData();
     void updateSetting(String key, String value);
}