# ToDo管理アプリ

## 概要

Spring Bootを使用して作成したToDo管理Webアプリケーションです。

JavaによるWebアプリケーション開発の学習を目的として、
MVCモデル、データベース操作、CRUD処理、入力チェックなどの基本的な実装を行いました。

## 使用技術

### Backend

* Java
* Spring Boot
* Spring MVC
* Spring Data JPA

### Frontend

* Thymeleaf
* HTML
* Bootstrap

### Database

* H2 Database

### Development Environment

* Eclipse
* Maven

## 機能一覧

### ToDo管理機能

* ToDo一覧表示
* ToDo追加
* ToDo編集
* ToDo削除

### 入力チェック機能

* タイトル未入力時のバリデーション

### 画面

* Bootstrapによる画面デザイン調整
* 一覧画面
* 登録画面
* 編集画面

## アプリケーション構成

```
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Spring Bootの一般的なレイヤ構成を意識し、
画面制御、業務処理、データアクセスの役割を分離しています。

## 起動方法

### 1. リポジトリを取得

```
git clone リポジトリURL
```

### 2. Eclipseでプロジェクトをインポート

Mavenプロジェクトとして読み込みます。

### 3. アプリケーションを起動

以下のクラスを実行してください。

```
TodoApplication.java
```

### 4. ブラウザでアクセス

```
http://localhost:8080
```

## データベースについて

本アプリケーションではH2 Databaseを使用しています。

開発・学習用途のため、インメモリデータベースとして利用しています。

そのため、アプリケーションを停止すると登録したデータは初期化されます。

## 作成目的

JavaおよびSpring BootによるWebアプリケーション開発の理解を深めるため作成しました。

以下の技術習得を目的としています。

* Spring Bootの基本構成理解
* MVCモデルの理解
* Thymeleafによる画面作成
* JPAによるデータベース操作
* CRUD機能の実装
* 入力バリデーションの実装

## 今後の改善予定

* 完了/未完了ステータス機能
* 期限日の追加
* 優先度機能
* 検索機能
* PostgreSQLなどの外部データベースへの移行
* ログイン機能の追加
