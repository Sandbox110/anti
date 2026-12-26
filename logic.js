"use strict";

// Chỉ nhận đúng một trong hai dạng liên kết của Phần 0.
function readGate(search, hash) {
  if (!search && !hash) return "gate";
  if (search && hash) return null;
  switch (search || hash) {
    case "?app=tiktok":
    case "#app=tiktok":
      return "gate";
    case "?het-gio=tiktok":
    case "#het-gio=tiktok":
      return "expired";
    default:
      return null;
  }
}

// Không đưa dữ liệu do URL của trang cung cấp vào lệnh cho MacroDroid.
function macroUrl(action, app, minutes) {
  if (app !== "tiktok") return null;
  if (action === "ticket" && minutes === 5) {
    return "http://127.0.0.1:8080/ve?app=tiktok&phut=5";
  }
  if (action === "home" && minutes === undefined) {
    return "http://127.0.0.1:8080/ve-nha?app=tiktok";
  }
  return null;
}

if (typeof module !== "undefined") module.exports = { readGate, macroUrl };
