"use strict";

const test = require("node:test");
const assert = require("node:assert/strict");
const { readFileSync } = require("node:fs");
const { join } = require("node:path");
const { readGate, macroUrl } = require("../logic.js");

test("Mở trang trực tiếp để thử cửa TikTok", () => {
  assert.equal(readGate("", ""), "gate");
});

test("Cửa và lúc hết hạn nhận cả liên kết # và liên kết ?", () => {
  for (const [key, result] of [["app", "gate"], ["het-gio", "expired"]]) {
    assert.equal(readGate("", "#" + key + "=tiktok"), result);
    assert.equal(readGate("?" + key + "=tiktok", ""), result);
  }
});

test("Chặn app khác, dữ liệu thiếu, lặp, xung đột và tham số tự thêm", () => {
  for (const input of [
    "app=", "app=TikTok", "app=x", "het-gio=instagram", "app=tiktok%00",
    "app=tiktok&app=tiktok", "het-gio=tiktok&app=tiktok", "phut=5",
    "app=tiktok&phut=15", "app=tiktok&url=https://example.org", "app=tiktok%26phut=5",
  ]) {
    assert.equal(readGate("?" + input, ""), null, input);
    assert.equal(readGate("", "#" + input), null, input);
  }
  assert.equal(readGate("?app=tiktok", "#het-gio=tiktok"), null);
});

test("Hai lệnh chỉ đi tới cổng nội bộ đã chọn", () => {
  assert.equal(macroUrl("ticket", "tiktok", 5), "http://127.0.0.1:8080/ve?app=tiktok&phut=5");
  assert.equal(macroUrl("home", "tiktok"), "http://127.0.0.1:8080/ve-nha?app=tiktok");
});

test("Không tự đổi kiểu số phút hoặc ghép chuỗi người dùng vào lệnh", () => {
  for (const value of [undefined, null, false, -5, 0, 1, 5.1, 10, 15, NaN, "5", "5&app=x"]) {
    assert.equal(macroUrl("ticket", "tiktok", value), null);
  }
  for (const app of ["", "x", "tiktok&phut=10", "tiktok/..", ["tiktok"]]) {
    assert.equal(macroUrl("ticket", app, 5), null);
    assert.equal(macroUrl("home", app), null);
  }
  assert.equal(macroUrl("home", "tiktok", 5), null);
  assert.equal(macroUrl("unknown", "tiktok"), null);
});

// Mô phỏng các phép so sánh ghi trong hướng dẫn. MacroDroid giữ vé trên điện thoại.
const guide = readFileSync(join(__dirname, "..", "HUONG-DAN-ANDROID.md"), "utf8");
const grant = guide.match(/\{system_time\} \+ (\d+)/);
const expired = (until, now) => until < now + 1;
const showAfterWait = (until, now, inTikTok) => inTikTok && until > 0 && expired(until, now);

test("Hướng dẫn khớp lệnh, vé 5 phút qua nửa đêm hết đúng tại giây thứ 300", () => {
  assert.ok(guide.includes(macroUrl("ticket", "tiktok", 5)));
  assert.ok(guide.includes(macroUrl("home", "tiktok")));
  assert.ok(guide.includes("{v=anti_tiktok} < {system_time} + 1"));
  const start = Date.parse("2026-12-31T23:58:00+07:00") / 1000;
  const until = start + Number(grant[1]);
  assert.equal(until, Date.parse("2027-01-01T00:03:00+07:00") / 1000);
  assert.equal(expired(0, start), true);
  assert.equal(expired(until, start), false);
  assert.equal(expired(until, until - 1), false);
  assert.equal(showAfterWait(until, until, true), true);
  assert.equal(expired(until, until + 1), true);
});

test("Lượt chờ cũ không gọi cửa khi rời TikTok, hủy vé hoặc có vé mới", () => {
  const now = 1_800_000_000;
  assert.equal(showAfterWait(now, now, false), false);
  assert.equal(showAfterWait(0, now, true), false);
  assert.equal(showAfterWait(now + 300, now, true), false);
});

test.todo("Phần 4 · Phân loại đêm vắt qua ngày và đêm không có dữ liệu");
test.todo("Phần 4 · Kiểm tra cùng app ngay trước, đúng và sau mốc mở lại 10 phút");
test.todo("Phần 4 · Nhập bản sao lưu hỏng phải giữ nguyên dữ liệu hiện có");
