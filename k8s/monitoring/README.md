# Monitoring stack (Prometheus + Grafana)

This stack is deployed once in the `monitoring` namespace and collects metrics for all 3 stages: `dev`, `staging`, and `prod`.

## Deploy

```bash
kubectl apply -f k8s/base/namespaces.yaml
kubectl apply -f k8s/monitoring/kube-state-metrics.yaml
kubectl apply -f k8s/monitoring/prometheus.yaml
kubectl apply -f k8s/monitoring/grafana.yaml
kubectl apply -f k8s/monitoring/ingress.yaml
```

## Access

```bash
kubectl -n monitoring port-forward svc/grafana 3000:3000
kubectl -n monitoring port-forward svc/prometheus 9090:9090
```

Or use ingress (Traefik):

- `grafana.monitoring.local`
- `prometheus.monitoring.local`

If needed, add to `/etc/hosts` with your node IP (or `127.0.0.1` when testing locally):

```text
<NODE_IP> grafana.monitoring.local prometheus.monitoring.local
```

Grafana default credentials:

- user: `admin`
- password: `admin123`

## Included dashboard

`K8s Stages Monitoring` includes:

- Pod CPU load (`dev`, `staging`, `prod`)
- Pod memory working set (`dev`, `staging`, `prod`)
- Node Ready state
- Readiness probe results (`kube_pod_status_ready`)
