# -*- coding: utf-8 -*-
"""Generate defense PPT for warehouse management system (15 slides, blue-white)."""
from pptx import Presentation
from pptx.util import Inches, Pt, Emu
from pptx.dml.color import RGBColor
from pptx.enum.shapes import MSO_SHAPE
from pptx.enum.text import PP_ALIGN, MSO_ANCHOR
from pptx.oxml.ns import qn
from copy import deepcopy
from lxml import etree

# ---------- palette ----------
PRIMARY = RGBColor(0x1F, 0x4E, 0x79)   # deep blue
ACCENT  = RGBColor(0x2E, 0x74, 0xB5)   # medium blue
LIGHT   = RGBColor(0xDD, 0xEB, 0xF7)   # light blue bg
LIGHT2  = RGBColor(0xEE, 0xF3, 0xFA)
GRAY    = RGBColor(0x59, 0x59, 0x59)
LGRAY   = RGBColor(0xBF, 0xBF, 0xBF)
WHITE   = RGBColor(0xFF, 0xFF, 0xFF)
DARK    = RGBColor(0x26, 0x26, 0x26)

FONT = "微软雅黑"

# ---------- presentation ----------
prs = Presentation()
prs.slide_width  = Inches(13.333)
prs.slide_height = Inches(7.5)
SW, SH = prs.slide_width, prs.slide_height
BLANK = prs.slide_layouts[6]


def set_font(run, size=18, bold=False, color=DARK, name=FONT):
    run.font.name = name
    run.font.size = Pt(size)
    run.font.bold = bold
    run.font.color.rgb = color
    # ensure east-asian font
    rPr = run._r.get_or_add_rPr()
    ea = rPr.find(qn('a:ea'))
    if ea is None:
        ea = etree.SubElement(rPr, qn('a:ea'))
    ea.set('typeface', name)


def add_textbox(slide, left, top, width, height, text, size=18, bold=False,
                color=DARK, align=PP_ALIGN.LEFT, anchor=MSO_ANCHOR.TOP):
    tb = slide.shapes.add_textbox(left, top, width, height)
    tf = tb.text_frame
    tf.word_wrap = True
    tf.margin_left = tf.margin_right = Emu(0)
    tf.margin_top = tf.margin_bottom = Emu(0)
    tf.vertical_anchor = anchor
    p = tf.paragraphs[0]
    p.alignment = align
    r = p.add_run()
    r.text = text
    set_font(r, size=size, bold=bold, color=color)
    return tb


def add_rect(slide, left, top, width, height, fill=PRIMARY, line=None):
    shp = slide.shapes.add_shape(MSO_SHAPE.RECTANGLE, left, top, width, height)
    shp.fill.solid()
    shp.fill.fore_color.rgb = fill
    if line is None:
        shp.line.fill.background()
    else:
        shp.line.color.rgb = line
        shp.line.width = Pt(0.75)
    shp.shadow.inherit = False
    return shp


def add_round_rect(slide, left, top, width, height, fill=LIGHT, line=ACCENT):
    shp = slide.shapes.add_shape(MSO_SHAPE.ROUNDED_RECTANGLE, left, top, width, height)
    try:
        shp.adjustments[0] = 0.12
    except Exception:
        pass
    shp.fill.solid()
    shp.fill.fore_color.rgb = fill
    shp.line.color.rgb = line
    shp.line.width = Pt(1)
    shp.shadow.inherit = False
    return shp


def slide_header(slide, title, idx=None):
    # top accent bar
    add_rect(slide, 0, 0, SW, Inches(0.15), fill=PRIMARY)
    # title
    add_textbox(slide, Inches(0.6), Inches(0.35), Inches(11), Inches(0.7),
                title, size=28, bold=True, color=PRIMARY)
    # underline
    add_rect(slide, Inches(0.6), Inches(1.15), Inches(1.2), Emu(38100), fill=ACCENT)
    add_rect(slide, Inches(1.85), Inches(1.15), Inches(10.9), Emu(12700), fill=LGRAY)
    # page number
    if idx is not None:
        add_textbox(slide, Inches(12.4), Inches(7.05), Inches(0.8), Inches(0.3),
                    f"{idx:02d}", size=10, color=LGRAY, align=PP_ALIGN.RIGHT)


def add_bullets(slide, left, top, width, height, items, size=18, color=DARK,
                line_spacing=1.35, bullet_color=ACCENT):
    tb = slide.shapes.add_textbox(left, top, width, height)
    tf = tb.text_frame
    tf.word_wrap = True
    tf.margin_left = Emu(0)
    for i, it in enumerate(items):
        p = tf.paragraphs[0] if i == 0 else tf.add_paragraph()
        p.alignment = PP_ALIGN.LEFT
        p.line_spacing = line_spacing
        p.space_after = Pt(6)
        r1 = p.add_run()
        r1.text = "■  "
        set_font(r1, size=size, bold=True, color=bullet_color)
        r2 = p.add_run()
        r2.text = it
        set_font(r2, size=size, color=color)
    return tb


# ============================================================
# Slide 1 — Cover
# ============================================================
s = prs.slides.add_slide(BLANK)
# full background light band
add_rect(s, 0, 0, SW, SH, fill=WHITE)
add_rect(s, 0, Inches(2.2), SW, Inches(3.1), fill=LIGHT)
add_rect(s, 0, Inches(2.2), Inches(0.35), Inches(3.1), fill=PRIMARY)
# school
add_textbox(s, Inches(1), Inches(0.9), Inches(11.3), Inches(0.6),
            "河南工程学院 · 软件学院", size=20, color=GRAY, align=PP_ALIGN.CENTER)
# title
add_textbox(s, Inches(1), Inches(2.55), Inches(11.3), Inches(1.1),
            "基于SpringBoot+Vue的仓库管理系统", size=40, bold=True,
            color=PRIMARY, align=PP_ALIGN.CENTER)
add_textbox(s, Inches(1), Inches(3.65), Inches(11.3), Inches(0.7),
            "设计与实现  ·  毕业设计答辩", size=22, color=ACCENT, align=PP_ALIGN.CENTER)
# info
add_textbox(s, Inches(1), Inches(5.7), Inches(11.3), Inches(0.45),
            "汇报人：软件工程专业   指导教师：XXX", size=18, color=DARK, align=PP_ALIGN.CENTER)
add_textbox(s, Inches(1), Inches(6.25), Inches(11.3), Inches(0.45),
            "2026 年 10 月", size=18, color=GRAY, align=PP_ALIGN.CENTER)

# ============================================================
# Slide 2 — Catalog
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "目  录  CONTENTS", idx=2)
catalog = [
    ("01", "项目背景与意义"),
    ("02", "相关技术介绍"),
    ("03", "系统功能需求"),
    ("04", "系统架构设计"),
    ("05", "数据库设计"),
    ("06", "核心模块演示"),
    ("07", "系统测试"),
    ("08", "总结与展望"),
]
# two columns
col_w = Inches(5.6)
col_h = Inches(0.75)
gap_y = Inches(0.25)
start_y = Inches(1.7)
for i, (num, name) in enumerate(catalog):
    col = i // 4
    row = i % 4
    x = Inches(0.9) + col * Inches(6.2)
    y = start_y + row * (col_h + gap_y)
    add_rect(s, x, y, Inches(0.85), col_h, fill=PRIMARY)
    add_textbox(s, x, y, Inches(0.85), col_h, num, size=20, bold=True,
                color=WHITE, align=PP_ALIGN.CENTER, anchor=MSO_ANCHOR.MIDDLE)
    add_rect(s, x + Inches(0.85), y, col_w - Inches(0.85), col_h, fill=LIGHT2)
    add_textbox(s, x + Inches(1.05), y, col_w - Inches(1.1), col_h, name,
                size=18, bold=True, color=DARK, anchor=MSO_ANCHOR.MIDDLE)

# ============================================================
# Slide 3 — Background & Significance
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "一、项目背景与意义", idx=3)
# left: background
add_round_rect(s, Inches(0.6), Inches(1.5), Inches(5.9), Inches(5.3))
add_textbox(s, Inches(0.9), Inches(1.7), Inches(5.4), Inches(0.5),
            "▎项目背景", size=20, bold=True, color=PRIMARY)
add_bullets(s, Inches(0.9), Inches(2.3), Inches(5.4), Inches(4.3), [
    "中小企业仓储多依赖人工记账、Excel 表格",
    "入库、出库、库存数据易脱节，盘点困难",
    "信息滞后导致积压或缺货，管理效率低",
    "亟需一套轻量化、可快速部署的库存管理系统",
], size=16)
# right: significance
add_round_rect(s, Inches(6.85), Inches(1.5), Inches(5.9), Inches(5.3), fill=LIGHT, line=ACCENT)
add_textbox(s, Inches(7.15), Inches(1.7), Inches(5.4), Inches(0.5),
            "▎项目意义", size=20, bold=True, color=PRIMARY)
add_bullets(s, Inches(7.15), Inches(2.3), Inches(5.4), Inches(4.3), [
    "入库 / 出库 / 库存数据一体化实时联动",
    "业务操作留痕，库存账实一致可追溯",
    "降低人工盘点成本，提升仓储周转率",
    "巩固 SpringBoot + Vue 全栈开发实践能力",
], size=16)

# ============================================================
# Slide 4 — Technologies
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "二、相关技术介绍", idx=4)
techs = [
    ("SpringBoot 2.7", "后端框架\n自动配置 · 内嵌容器\n快速 RESTful 接口开发"),
    ("MyBatis", "持久层框架\nSQL 灵活可控\n对象关系映射"),
    ("MySQL 8", "关系型数据库\n事务支持 · 索引优化\n存储业务核心数据"),
    ("Vue3 + Element Plus", "前端技术栈\n组件化开发\nAxios 异步交互"),
]
card_w = Inches(2.85)
card_h = Inches(4.6)
gap = Inches(0.25)
total = card_w * 4 + gap * 3
start_x = (SW - total) // 2
for i, (name, desc) in enumerate(techs):
    x = start_x + i * (card_w + gap)
    y = Inches(1.7)
    add_round_rect(s, x, y, card_w, card_h, fill=WHITE, line=ACCENT)
    # top color band
    add_rect(s, x, y, card_w, Inches(0.9), fill=PRIMARY)
    add_textbox(s, x, y, card_w, Inches(0.9), name, size=17, bold=True,
                color=WHITE, align=PP_ALIGN.CENTER, anchor=MSO_ANCHOR.MIDDLE)
    # description
    tb = s.shapes.add_textbox(x + Inches(0.2), y + Inches(1.1),
                              card_w - Inches(0.4), card_h - Inches(1.2))
    tf = tb.text_frame
    tf.word_wrap = True
    for j, line in enumerate(desc.split("\n")):
        p = tf.paragraphs[0] if j == 0 else tf.add_paragraph()
        p.alignment = PP_ALIGN.CENTER
        p.line_spacing = 1.4
        r = p.add_run()
        r.text = line
        set_font(r, size=15 if j else 16, bold=(j == 0),
                 color=PRIMARY if j == 0 else GRAY)

# ============================================================
# Slide 5 — Functional Requirements (5 modules tree)
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "三、系统功能需求", idx=5)
# root
root_w = Inches(3.0)
root_h = Inches(0.8)
root_x = (SW - root_w) // 2
root_y = Inches(1.5)
add_round_rect(s, root_x, root_y, root_w, root_h, fill=PRIMARY, line=PRIMARY)
add_textbox(s, root_x, root_y, root_w, root_h, "仓库管理系统",
            size=20, bold=True, color=WHITE,
            align=PP_ALIGN.CENTER, anchor=MSO_ANCHOR.MIDDLE)
# 5 modules
modules = [
    ("用户管理", "登录认证\n用户增删改查"),
    ("商品管理", "商品信息维护\n分类与上下架"),
    ("入库管理", "入库单录入\n库存自动累加"),
    ("出库管理", "出库单录入\n库存校验扣减"),
    ("库存查询", "实时库存查看\n多条件检索"),
]
mw = Inches(2.3)
mh = Inches(1.7)
gap = Inches(0.18)
total = mw * 5 + gap * 4
sx = (SW - total) // 2
sy = Inches(3.6)
# connector line from root to modules
add_rect(s, (SW - Inches(8)) // 2, root_y + root_h + Inches(0.05),
         Inches(8), Emu(12700), fill=ACCENT)
add_rect(s, root_x + root_w//2 - Emu(6350), root_y + root_h,
         Emu(12700), Inches(0.4), fill=ACCENT)
for i, (name, desc) in enumerate(modules):
    x = sx + i * (mw + gap)
    # vertical connector
    add_rect(s, x + mw//2 - Emu(6350), root_y + root_h + Inches(0.4),
             Emu(12700), sy - root_y - root_h - Inches(0.4), fill=ACCENT)
    add_round_rect(s, x, sy, mw, mh, fill=LIGHT, line=ACCENT)
    add_textbox(s, x, sy + Inches(0.15), mw, Inches(0.5), name,
                size=17, bold=True, color=PRIMARY, align=PP_ALIGN.CENTER)
    tb = s.shapes.add_textbox(x + Inches(0.1), sy + Inches(0.7),
                              mw - Inches(0.2), mh - Inches(0.8))
    tf = tb.text_frame; tf.word_wrap = True
    for j, line in enumerate(desc.split("\n")):
        p = tf.paragraphs[0] if j == 0 else tf.add_paragraph()
        p.alignment = PP_ALIGN.CENTER
        r = p.add_run(); r.text = line
        set_font(r, size=12, color=GRAY)

# ============================================================
# Slide 6 — Architecture (4 layers)
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "四、系统架构设计", idx=6)
layers = [
    ("表现层  Presentation", "Vue3 + Element Plus + Axios CDN  →  浏览器交互与页面渲染", PRIMARY),
    ("业务层  Service",     "SpringBoot 业务逻辑处理  →  入库 / 出库 / 库存联动核心", ACCENT),
    ("数据访问层  DAO",      "MyBatis 映射接口  →  SQL 执行与结果集封装", RGBColor(0x5B, 0x9B, 0xD5)),
    ("数据层  Data",        "MySQL 8  →  sys_user / product / inventory / in_stock / out_stock",
                            RGBColor(0x9D, 0xC3, 0xE6)),
]
ly = Inches(1.6)
lh = Inches(1.05)
lgap = Inches(0.18)
lx = Inches(1.2)
lw = Inches(10.9)
for i, (name, desc, color) in enumerate(layers):
    y = ly + i * (lh + lgap)
    add_rect(s, lx, y, lw, lh, fill=color)
    add_textbox(s, lx + Inches(0.3), y + Inches(0.12), Inches(3.5), Inches(0.45),
                name, size=18, bold=True, color=WHITE)
    add_textbox(s, lx + Inches(0.3), y + Inches(0.55), lw - Inches(0.6), Inches(0.45),
                desc, size=14, color=WHITE)
    if i < 3:
        # down arrow
        ax = lx + lw//2 - Inches(0.15)
        ay = y + lh + Emu(2000)
        arr = s.shapes.add_shape(MSO_SHAPE.DOWN_ARROW, ax, ay, Inches(0.3), lgap - Emu(4000))
        arr.fill.solid(); arr.fill.fore_color.rgb = LGRAY
        arr.line.fill.background()

# ============================================================
# Slide 7 — Database design
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "五、数据库设计", idx=7)
tables = [
    ("sys_user",     "用户表",       "id / 用户名 / 密码 / 角色"),
    ("product",      "商品表",       "id / 名称 / 分类 / 单价 / 规格"),
    ("inventory",    "库存表",       "商品ID / 当前库存数量 / 预警阈值"),
    ("in_stock",     "入库单表",     "单号 / 商品ID / 数量 / 时间 / 操作人"),
    ("out_stock",    "出库单表",     "单号 / 商品ID / 数量 / 时间 / 操作人"),
]
ty = Inches(1.6)
row_h = Inches(0.78)
tx = Inches(0.8)
tw = Inches(11.7)
# header row
add_rect(s, tx, ty, tw, row_h, fill=PRIMARY)
heads = [("表名", 2.6), ("说明", 2.2), ("主要字段", 6.9)]
hx = tx
for h, w in heads:
    add_textbox(s, hx + Inches(0.2), ty, Inches(w - 0.2), row_h, h,
                size=15, bold=True, color=WHITE, anchor=MSO_ANCHOR.MIDDLE)
    hx += Inches(w)
# rows
for i, (t, desc, fields) in enumerate(tables):
    y = ty + row_h * (i + 1)
    bg = LIGHT2 if i % 2 == 0 else WHITE
    add_rect(s, tx, y, tw, row_h, fill=bg)
    hx = tx
    for val, w in zip([t, desc, fields], [2.6, 2.2, 6.9]):
        add_textbox(s, hx + Inches(0.2), y, Inches(w - 0.2), row_h, val,
                    size=14, color=DARK, anchor=MSO_ANCHOR.MIDDLE,
                    bold=(val == t))
        hx += Inches(w)
add_textbox(s, Inches(0.8), Inches(6.4), Inches(11.7), Inches(0.5),
            "关系：product 1 — 1 inventory；product 1 — N in_stock / out_stock",
            size=14, bold=True, color=ACCENT)

# ============================================================
# Slides 8-12 — Module demos
# ============================================================
def module_slide(idx, title, points, highlight=None):
    s = prs.slides.add_slide(BLANK)
    slide_header(s, title, idx=idx)
    # left: bullet points
    add_bullets(s, Inches(0.7), Inches(1.7), Inches(7.2), Inches(5.2),
                points, size=18, line_spacing=1.5)
    # right: highlight box
    if highlight:
        add_round_rect(s, Inches(8.2), Inches(1.8), Inches(4.5), Inches(4.6),
                       fill=LIGHT, line=ACCENT)
        add_textbox(s, Inches(8.45), Inches(2.0), Inches(4.1), Inches(0.5),
                    "▎核心要点", size=18, bold=True, color=PRIMARY)
        add_bullets(s, Inches(8.45), Inches(2.6), Inches(4.1), Inches(3.6),
                    highlight, size=14, line_spacing=1.4)
    return s


module_slide(8, "六、用户管理模块",
    ["登录：用户名 + 密码校验，签发会话状态",
     "用户列表：分页展示、按用户名模糊检索",
     "新增用户：表单校验、密码加密存储",
     "编辑 / 删除：支持角色区分与状态启停",
     "退出登录：清除会话，返回登录页"],
    highlight=["权限边界清晰",
               "密码不回显明文",
               "操作日志留痕"])

module_slide(9, "七、商品管理模块",
    ["商品列表：名称、分类、单价、规格分页展示",
     "新增商品：图片可选、分类下拉选择",
     "编辑商品：信息修改后实时同步库存表",
     "删除商品：存在库存时禁止物理删除",
     "搜索：按名称 / 分类组合条件查询"],
    highlight=["商品与库存一一对应",
               "删除前库存校验",
               "数据一致性保障"])

# Slide 10 — Inbound (emphasize inventory linkage)
s = prs.slides.add_slide(BLANK)
slide_header(s, "八、入库管理模块", idx=10)
add_bullets(s, Inches(0.7), Inches(1.7), Inches(7.2), Inches(5.2), [
    "选择商品 → 填写入库数量、备注",
    "提交后写入 in_stock 入库单记录",
    "同一事务内累加 inventory 库存数量",
    "支持按时间、商品、操作人查询入库流水",
    "异常回滚：任一步失败整体回滚，保证一致",
], size=18, line_spacing=1.5)
add_round_rect(s, Inches(8.2), Inches(1.8), Inches(4.5), Inches(4.6),
               fill=RGBColor(0xFF, 0xF2, 0xCC), line=RGBColor(0xBF, 0x90, 0x00))
add_textbox(s, Inches(8.45), Inches(2.0), Inches(4.1), Inches(0.5),
            "▎联动库存（重点）", size=18, bold=True, color=RGBColor(0xBF, 0x90, 0x00))
add_bullets(s, Inches(8.45), Inches(2.6), Inches(4.1), Inches(3.6), [
    "入库单 ↔ 库存更新同事务",
    "in_stock 写入成功后 inventory += qty",
    "库存表实时反映最新可用量",
], size=14, line_spacing=1.4,
   bullet_color=RGBColor(0xBF, 0x90, 0x00))

# Slide 11 — Outbound (emphasize stock check)
s = prs.slides.add_slide(BLANK)
slide_header(s, "九、出库管理模块", idx=11)
add_bullets(s, Inches(0.7), Inches(1.7), Inches(7.2), Inches(5.2), [
    "选择商品 → 填写出库数量、领用信息",
    "提交前先校验当前库存是否充足",
    "库存充足：写入 out_stock 并扣减库存",
    "库存不足：拦截操作并提示具体差额",
    "出库流水可追溯到操作人与时间",
], size=18, line_spacing=1.5)
add_round_rect(s, Inches(8.2), Inches(1.8), Inches(4.5), Inches(4.6),
               fill=RGBColor(0xFD, 0xE9, 0xE9), line=RGBColor(0xC0, 0x39, 0x4A))
add_textbox(s, Inches(8.45), Inches(2.0), Inches(4.1), Inches(0.5),
            "▎库存校验（重点）", size=18, bold=True, color=RGBColor(0xC0, 0x39, 0x4A))
add_bullets(s, Inches(8.45), Inches(2.6), Inches(4.1), Inches(3.6), [
    "出库前 qty ≤ inventory 校验",
    "不足时拒绝扣减，防止负库存",
    "扣减与出库单写入同事务提交",
], size=14, line_spacing=1.4,
   bullet_color=RGBColor(0xC0, 0x39, 0x4A))

# Slide 12 — Inventory query
s = prs.slides.add_slide(BLANK)
slide_header(s, "十、库存查询模块", idx=12)
add_bullets(s, Inches(0.7), Inches(1.7), Inches(7.2), Inches(5.2), [
    "实时展示所有商品当前库存数量",
    "按商品名称 / 分类关键字检索",
    "低库存预警：低于阈值高亮提示",
    "关联展示最近入库、出库时间",
    "支持一键导出当前库存清单",
], size=18, line_spacing=1.5)
add_round_rect(s, Inches(8.2), Inches(1.8), Inches(4.5), Inches(4.6),
               fill=LIGHT, line=ACCENT)
add_textbox(s, Inches(8.45), Inches(2.0), Inches(4.1), Inches(0.5),
            "▎设计要点", size=18, bold=True, color=PRIMARY)
add_bullets(s, Inches(8.45), Inches(2.6), Inches(4.1), Inches(3.6), [
    "多表联合查询 product + inventory",
    "分页加载，避免一次拉取全量",
    "预警阈值在商品维护中可配",
], size=14, line_spacing=1.4)

# ============================================================
# Slide 13 — Testing
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "十一、系统测试", idx=13)
cases = [
    ("TC-01", "用户登录",     "输入正确用户名 / 密码",         "登录成功，跳转主页",   "通过"),
    ("TC-02", "正常入库",     "商品A入库 50 件",               "库存由 100 → 150",     "通过"),
    ("TC-03", "超额出库",     "商品B库存 20，出库 50",         "提示库存不足，未扣减", "通过"),
    ("TC-04", "库存查询",     "按商品名关键字模糊搜索",        "返回匹配分页结果",     "通过"),
]
ty = Inches(1.6)
row_h = Inches(0.85)
tx = Inches(0.6)
cols = [("编号", 1.2), ("测试项", 2.0), ("操作步骤", 3.6), ("预期 / 实际结果", 4.3), ("结论", 1.4)]
tw = sum(w for _, w in cols)
# header
add_rect(s, tx, ty, Inches(tw), row_h, fill=PRIMARY)
hx = tx
for h, w in cols:
    add_textbox(s, hx + Inches(0.15), ty, Inches(w - 0.15), row_h, h,
                size=14, bold=True, color=WHITE, anchor=MSO_ANCHOR.MIDDLE)
    hx += Inches(w)
for i, row in enumerate(cases):
    y = ty + row_h * (i + 1)
    bg = LIGHT2 if i % 2 == 0 else WHITE
    add_rect(s, tx, y, Inches(tw), row_h, fill=bg)
    hx = tx
    for val, (_, w) in zip(row, cols):
        color = RGBColor(0x2E, 0x7D, 0x32) if val == "通过" else DARK
        bold = (val == "通过")
        add_textbox(s, hx + Inches(0.15), y, Inches(w - 0.15), row_h, val,
                    size=13, color=color, bold=bold, anchor=MSO_ANCHOR.MIDDLE)
        hx += Inches(w)
add_textbox(s, Inches(0.6), Inches(6.5), Inches(12), Inches(0.4),
            "结论：核心业务流程全部通过，入库累加 / 出库校验逻辑符合预期。",
            size=14, bold=True, color=PRIMARY)

# ============================================================
# Slide 14 — Summary & Outlook
# ============================================================
s = prs.slides.add_slide(BLANK)
slide_header(s, "十二、总结与展望", idx=14)
add_round_rect(s, Inches(0.6), Inches(1.5), Inches(5.9), Inches(5.3))
add_textbox(s, Inches(0.9), Inches(1.7), Inches(5.4), Inches(0.5),
            "▎工作总结", size=20, bold=True, color=PRIMARY)
add_bullets(s, Inches(0.9), Inches(2.3), Inches(5.4), Inches(4.3), [
    "完成 5 大功能模块的设计与编码",
    "实现入库 / 出库与库存的事务联动",
    "前后端分离，RESTful 接口交互",
    "通过典型测试用例，业务流程可用",
], size=16)
add_round_rect(s, Inches(6.85), Inches(1.5), Inches(5.9), Inches(5.3),
               fill=LIGHT, line=ACCENT)
add_textbox(s, Inches(7.15), Inches(1.7), Inches(5.4), Inches(0.5),
            "▎未来展望", size=20, bold=True, color=PRIMARY)
add_bullets(s, Inches(7.15), Inches(2.3), Inches(5.4), Inches(4.3), [
    "引入数据可视化看板，展示库存趋势",
    "接入短信 / 邮件进行低库存预警",
    "支持多仓库、多角色精细化权限",
    "补充单元测试与 Docker 一键部署",
], size=16)

# ============================================================
# Slide 15 — Thanks
# ============================================================
s = prs.slides.add_slide(BLANK)
add_rect(s, 0, 0, SW, SH, fill=WHITE)
add_rect(s, 0, Inches(2.6), SW, Inches(2.3), fill=LIGHT)
add_rect(s, 0, Inches(2.6), Inches(0.35), Inches(2.3), fill=PRIMARY)
add_textbox(s, Inches(1), Inches(2.95), Inches(11.3), Inches(1.1),
            "致  谢", size=54, bold=True, color=PRIMARY, align=PP_ALIGN.CENTER)
add_textbox(s, Inches(1), Inches(4.05), Inches(11.3), Inches(0.7),
            "Thanks  for  Your  Attention", size=20, color=ACCENT, align=PP_ALIGN.CENTER)
add_textbox(s, Inches(1), Inches(5.6), Inches(11.3), Inches(0.6),
            "恳请各位老师批评指正", size=20, color=GRAY, align=PP_ALIGN.CENTER)

# ---------- save ----------
out = r"C:\Users\she\Doubao\chats\2026-10-19\new-chat\warehouse-system\docs\仓库管理系统答辩PPT.pptx"
prs.save(out)
print("OK", out, "slides=", len(prs.slides.__iter__.__self__._sldIdLst))
