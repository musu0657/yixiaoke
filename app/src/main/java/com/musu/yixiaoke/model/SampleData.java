package com.musu.yixiaoke.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* 该类为骨架期唯一数据出口*/
public final class SampleData {
    private static final List<Project> PROJECTS = new ArrayList<>();
    /*该文案仅为示例，最终内容以后续调研内容整理为准*/
    static {
        PROJECTS.add(new Project(1, "京剧脸谱", Project.CATEGORY_DRAMA, "北京", 3,
                "示例：一笔一色，把忠奸善恶画在脸上"));
        PROJECTS.add(new Project(2, "景泰蓝制作技艺", Project.CATEGORY_CRAFT, "北京", 3,
                "示例：铜胎掐丝，点蓝烧窑，一件器物上百道工序"));
        PROJECTS.add(new Project(3, "北京兔儿爷", Project.CATEGORY_FINE_ART, "北京", 1,
                "示例：中秋应节的泥塑小神，兔首人身披甲胄"));
        PROJECTS.add(new Project(4, "杨柳青木版年画", Project.CATEGORY_FINE_ART, "天津", 2,
                "示例：五色套印，把吉祥年景贴上门楣"));
        PROJECTS.add(new Project(5, "景德镇手工制瓷", Project.CATEGORY_CRAFT, "江西", 3,
                "示例：一坯二土，七十二道工序方能成瓷"));
        PROJECTS.add(new Project(6, "苏绣", Project.CATEGORY_CRAFT, "江苏", 2,
                "示例：一根丝线劈成十六股，针脚细过发丝"));
        PROJECTS.add(new Project(7, "皮影戏", Project.CATEGORY_DRAMA, "陕西", 2,
                "示例：灯影之下，一张驴皮演千军万马"));
        PROJECTS.add(new Project(8, "二十四节气", Project.CATEGORY_FOLK, "全国", 1,
                "示例：顺天应时的农耕时间表，至今仍在用"));
        PROJECTS.add(new Project(9, "祭灶", Project.CATEGORY_FOLK, "北方地区", 1,
                "腊月廿三送灶王，糖瓜粘嘴，上天言好事",
                join("祭灶源于上古对火与灶的崇拜，为先秦以来岁末祭祀之一，灶被视为一家饮食所系。",
                        "汉代以后灶神逐渐人格化，被赋予督察一家善恶、岁末上天禀报的职能，由此形成“上天言好事，下界保平安”的说法。",
                        "唐宋以降，祭灶成为年节序列的起点，民间有“过了小年就是年”之谚。日期南北有别：北方多在腊月二十三，南方多在二十四，民间以“官三民四船五”解释这一差异。",
                        "供品以麦芽糖制的糖瓜为主，取其黏甜，意在让灶神“嘴甜”，多说好话。这一习俗至今仍广泛存在于家庭年节活动中。"),
                "备糖瓜/清扫灶台/贴灶王像/摆供上香/送灶/换新像",
                join("祭灶属民俗类项目，没有单一代表性传承人，它以家庭为单位代际相传：",
                        "长辈在腊月廿三前后带着孩子买糖瓜、擦灶台、贴灶王像，一边做一边讲“灶王爷一年到头看着咱家”。",
                        "这类口述是习俗延续的主要方式，也是民俗类非遗与技艺类最大的不同——传承的载体不是某位师傅的手艺，而是一家人每年重复的那套动作与说法。")));
    }
    //私有化构造函数，禁止外部new实例化
    private SampleData() {
    }

    /** 把多段文本拼成一个字符串：替代跨行 + 拼接，杜绝少写加号导致的语法错误 */
    private static String join(String... parts) {
        return String.join("", parts);
    }

    public static List<Project> all() {
        return Collections.unmodifiableList(PROJECTS);
    }

    public static Project findById(int id) {
        for (Project project : PROJECTS) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null;
    }
}
