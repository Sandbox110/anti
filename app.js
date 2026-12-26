"use strict";

const title = document.getElementById("title");
const detail = document.getElementById("detail");
const actions = document.getElementById("actions");
const retry = document.getElementById("retry");

function render() {
  const state = readGate(location.search, location.hash);
  actions.hidden = !state;
  retry.hidden = Boolean(state);

  if (state === "gate") {
    title.textContent = "Mở TikTok?";
    detail.textContent = "Nếu bạn vẫn ở TikTok sau 5 phút, ANTI sẽ hỏi lại.";
  } else if (state === "expired") {
    title.textContent = "Đã hết 5 phút";
    detail.textContent = "Bạn muốn dừng ở đây hay mở TikTok thêm 5 phút?";
  } else {
    title.textContent = "Liên kết chưa đúng";
    detail.textContent = "Bản thử này chỉ dùng cho TikTok. Chưa có lệnh nào được gửi.";
  }
}

function send(action, minutes) {
  if (!readGate(location.search, location.hash)) return;
  const url = macroUrl(action, "tiktok", minutes);
  if (url) location.assign(url);
}

document.getElementById("home").addEventListener("click", () => send("home"));
document.getElementById("ticket").addEventListener("click", () => send("ticket", 5));
window.addEventListener("hashchange", render);
render();
