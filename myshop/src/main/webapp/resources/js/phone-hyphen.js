(function (global) {
  'use strict';

  // 숫자만 추출 후 한국 전화번호 규칙에 맞춰 하이픈 삽입
  function formatPhoneKR(value) {
    const only = String(value || '').replace(/\D/g, '');

    // 02(서울) 처리: 총 9~10자리 (예: 02-123-4567 / 02-1234-5678)
    if (only.startsWith('02')) {
      const d = only.slice(0, 10); // 최대 10자리
      if (d.length <= 2) return d;
      if (d.length <= 5) return d.slice(0, 2) + '-' + d.slice(2);
      if (d.length <= 9) return d.slice(0, 2) + '-' + d.slice(2, d.length - 4) + '-' + d.slice(d.length - 4);
      return d.slice(0, 2) + '-' + d.slice(2, 6) + '-' + d.slice(6, 10);
    }

    // 그 외(휴대폰 010/011…, 지역번호 031/064 등): 최대 11자리
    const d = only.slice(0, 11);
    if (d.length <= 3) return d;
    if (d.length <= 7)  return d.slice(0, 3) + '-' + d.slice(3);
    if (d.length <= 10) return d.slice(0, 3) + '-' + d.slice(3, d.length - 4) + '-' + d.slice(d.length - 4);
    return d.slice(0, 3) + '-' + d.slice(3, 7) + '-' + d.slice(7, 11);
  }

  // 특정 "n번째 숫자" 기준으로 커서 위치 복원
  function setCaretByDigitIndex(el, digitIndex) {
    const v = el.value || '';
    let count = 0, pos = 0;
    for (; pos < v.length; pos++) {
      if (/\d/.test(v[pos])) count++;
      if (count >= digitIndex) break;
    }
    const newPos = (digitIndex === 0) ? 0 : Math.min(pos + 1, v.length);
    try { el.setSelectionRange(newPos, newPos); } catch (_e) {}
  }

  // 중복 바인딩 방지
  const bound = new WeakSet();

  // 공개 함수: 자동 하이픈 + (옵션) 다른 인풋으로 동기화
  function attachAutoHyphen(el, opts) {
    if (!el || bound.has(el)) return;
    const options = opts || {};
    const syncTarget = options.syncTarget || null;

    let targetEdited = false;
    if (syncTarget) {
      syncTarget.addEventListener('input', function () { targetEdited = true; }, { passive: true });
    }

    el.addEventListener('input', function (e) {
      const oldVal = e.target.value;
      const caret  = e.target.selectionStart || 0;
      const leftDigits = oldVal.slice(0, caret).replace(/\D/g, '').length;

      const formatted = formatPhoneKR(oldVal);
      if (formatted !== oldVal) {
        e.target.value = formatted;
        setCaretByDigitIndex(e.target, leftDigits);
      }

      // 대상이 비어있거나 아직 사용자가 직접 수정하지 않았다면 동기화
      if (syncTarget && (!targetEdited || !syncTarget.value)) {
        syncTarget.value = formatted;
        try {
          const end = syncTarget.value.length;
          syncTarget.setSelectionRange(end, end);
        } catch (_e) {}
      }
    }, { passive: true });

    el.addEventListener('blur', function (e) {
      e.target.value = formatPhoneKR(e.target.value);
    });

    // 초기값이 있으면 한 번 정규화
    if (el.value) el.value = formatPhoneKR(el.value);

    bound.add(el);
  }

  // 전역으로는 attachAutoHyphen만 노출
  global.attachAutoHyphen = attachAutoHyphen;

})(window);
