# 🎮 Adam Asmaca (Hangman) - Android Uygulaması

![Android](https://img.shields.io/badge/Android-Java-green?logo=android)
![Status](https://img.shields.io/badge/Project-Completed-brightgreen)
![Game](https://img.shields.io/badge/Game-Hangman-blue)

---

## 📌 Proje Hakkında

Bu proje, Android Studio kullanılarak Java ile geliştirilmiş klasik **Adam Asmaca (Hangman)** oyunudur.  
Kullanıcı rastgele seçilen kelimeyi harf tahmin ederek bulmaya çalışır.

---

## 🎯 Özellikler

- Rastgele kelime seçimi
- Harf tahmin sistemi
- Doğru ve yanlış tahmin kontrolü
- 7 yanlış tahmin hakkı
- Adam asmaca görsellerinin aşamalı değişimi
- Kazanma / kaybetme ekranı
- Kullanılan harflerin gösterilmesi
- Yeni oyun başlatma özelliği

---

## 🧠 Oyun Mantığı

- Oyun rastgele bir kelime ile başlar
- Kullanıcı harf tahmin eder
- Doğru harfler kelimeye yerleşir
- Yanlış tahminlerde can azalır
- 7 yanlış tahminde oyun biter
- Kelime tamamen bulunursa oyun kazanılır

---

## 🏗️ Proje Yapısı

### GameManager
- Oyunun tüm mantığını yönetir
- Kelime seçimi ve tahmin kontrolü
- Oyun durumunu günceller

### GameState
- Oyun durumlarını temsil eder:
  - Running (devam ediyor)
  - Won (kazanıldı)
  - Lost (kaybedildi)

### MainActivity
- Ana ekranı yönetir
- Oyunu başlatır

---

## 🛠️ Kullanılan Teknolojiler

- Java ☕
- Android Studio
- Android SDK
- ConstraintLayout
- Material Design

---

## 🚀 Kurulum

```bash
git clone https://github.com/kullaniciadi/adam-asmaca.git
