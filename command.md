## Docker

根据项目中的 `docker-compose.yml` 启动容器（后台运行 / 前台运行并实时输出日志）

```bash
docker compose up -d
docker compose up
```

停止由 `docker-compose.yml` 启动的容器（仅停止保留容器 / 停止并删除容器，数据卷均保留）

```bash
docker compose stop
docker compose down
```

查看 Docker 容器（仅运行中 / 包括已停止的）

```bash
docker ps
docker ps -a
```

## MySQL

本地进入 MySQL 容器命令行

```bash
docker exec -it kosmiflow-mysql mysql -uroot -p123456 kosmiflow
```

退出 MySQL 命令行

```sql
exit
```