/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
use crate::utils::*;  use std::path::Path;

pub fn exynos_balance() {
    let gpu_path = "/sys/kernel/gpu";
    if Path::new(gpu_path).exists() {
        let avail = format!("{}/gpu_available_frequencies", gpu_path);
        if let (Some(max_freq), Some(min_freq)) = (which_maxfreq(&avail), which_minfreq(&avail)) {
            write_lock(&max_freq.to_string(), &format!("{}/gpu_max_clock", gpu_path));
            write_lock(&min_freq.to_string(), &format!("{}/gpu_min_clock", gpu_path));
        }
    }

    if let Ok(mut paths) = glob::glob("/sys/devices/platform/**/*.mali") {
        if let Some(Ok(path)) = paths.next() {
            write_lock("coarse_demand", &format!("{}/power_policy", path.display()));
        }
    }

    if let Ok(paths) = glob::glob("/sys/class/devfreq/*devfreq_mif*") {
        for path in paths.flatten() {
            if let Some(p_str) = path.to_str() {
                devfreq_unlock(p_str);
            }
        }
    }
}

pub fn exynos_performance() {
    let lite_mode = get_litemode();
    let gpu_path = "/sys/kernel/gpu";

    if Path::new(gpu_path).exists() {
        let avail = format!("{}/gpu_available_frequencies", gpu_path);
        if let Some(max_freq) = which_maxfreq(&avail) {
            write_lock(&max_freq.to_string(), &format!("{}/gpu_max_clock", gpu_path));

            if lite_mode {
                if let Some(mid_freq) = which_midfreq(&avail) {
                    write_lock(&mid_freq.to_string(), &format!("{}/gpu_min_clock", gpu_path));
                }
            } else {
                write_lock(&max_freq.to_string(), &format!("{}/gpu_min_clock", gpu_path));
            }
        }
    }

    if let Ok(mut paths) = glob::glob("/sys/devices/platform/**/*.mali") {
        if let Some(Ok(path)) = paths.next() {
            write_lock("always_on", &format!("{}/power_policy", path.display()));
        }
    }

    if let Ok(paths) = glob::glob("/sys/class/devfreq/*devfreq_mif*") {
        for path in paths.flatten() {
            if let Some(p_str) = path.to_str() {
                if lite_mode { devfreq_mid_perf(p_str); } else { devfreq_max_perf(p_str); }
            }
        }
    }
}

pub fn exynos_powersave() {
    // **DVFS يبقى حيًّا في وضع الاقتصاد.**
    //
    // كان يكتب أدنى تردّد في `gpu_min_clock` و`gpu_max_clock` معًا، فيُجمّد الرسوم على
    // أدنى نقطة ولا تستطيع الصعود عند التمرير أو الانتقال — وهو أصل اللاغ المقيس على
    // جهاز المالك (Exynos). الصواب: أرضية عتادية + سقف متوسط، فيوفّر السقف الطاقة عند
    // الحمل الثقيل ويسمح للـDVFS بالصعود عند الحاجة.
    let gpu_path = "/sys/kernel/gpu";
    if Path::new(gpu_path).exists() {
        let avail = format!("{}/gpu_available_frequencies", gpu_path);
        let max_freq = which_midfreq(&avail).or_else(|| which_maxfreq(&avail));
        if let (Some(min_freq), Some(max_freq)) = (which_minfreq(&avail), max_freq) {
            write_lock(&min_freq.to_string(), &format!("{}/gpu_min_clock", gpu_path));
            write_lock(&max_freq.to_string(), &format!("{}/gpu_max_clock", gpu_path));
        }
    }

    // سياسة Mali: احتساب الطلب الخشن يسمح بالصعود والهبوط بدل التثبيت على نقطة واحدة.
    if let Ok(mut paths) = glob::glob("/sys/devices/platform/**/*.mali") {
        if let Some(Ok(path)) = paths.next() {
            write_lock("coarse_demand", &format!("{}/power_policy", path.display()));
        }
    }
}
