package gbcorp.c133.nexorion.pro.ui.composable.screen.article

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import gbcorp.c133.nexorion.pro.ui.composable.screen.home.ArticleData

data class FullArticle(
    val id: Int,
    val data: ArticleData,
    val content: String,
)

val fullArticles = listOf(
    FullArticle(
        id = 1,
        data = ArticleData(
            id = 1,
            title = "Architecting for Observability at Scale",
            subtitle = "Building telemetry and SRE practices that catch failures before users do",
            imageUrl = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=800",
        ),
        content = """Observability has matured from a DevOps buzzword into a foundational engineering discipline — yet many enterprises still treat monitoring as an afterthought bolted onto production systems.

The distinction between monitoring and observability matters. Monitoring tells you when something is wrong; observability tells you why. For complex distributed systems with dozens of interdependent microservices, that distinction is the difference between a 20-minute incident and a 4-hour outage.

The three pillars remain logs, metrics, and traces — but the art lies in correlating them:

Structured Logging — Unstructured logs become unmanageable at scale. Structured JSON logging with consistent correlation IDs lets you jump from a metric spike directly to the individual request traces and log lines that caused it.

Distributed Tracing — In microservice architectures, a single user request touches six, eight, or twelve services. Distributed tracing (OpenTelemetry is now the de facto standard) reconstructs that entire journey, pinpointing where latency accumulates and where errors propagate.

Service Level Objectives — SLOs shift the conversation from "is the system up?" to "is the system delivering value to users?" Defining error budgets creates shared accountability between product and engineering teams and provides a principled framework for deciding when to prioritise reliability over new features.

Alert Fatigue — The biggest observability failure mode is not insufficient data, but too much of it. Effective alerting is ruthless about signal-to-noise. Every alert that doesn't require immediate human action should be suppressed, reclassified, or automated away.

NexOrion's SRE practice designs observability architectures that give on-call engineers actionable signals from day one.""",
    ),
    FullArticle(
        id = 2,
        data = ArticleData(
            id = 2,
            title = "The FinOps Imperative in Multi-Cloud",
            subtitle = "Cloud spend governance frameworks that align engineers with commercial outcomes",
            imageUrl = "https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=800",
        ),
        content = """Cloud cost governance has evolved from a finance function into a cross-functional engineering discipline. Organisations running multi-cloud workloads without a structured FinOps practice routinely discover that 30–40% of their cloud spend delivers no measurable business value.

The FinOps Foundation's crawl-walk-run framework provides a useful maturity model, but the cultural dimension is often under-indexed:

Engineering Ownership of Cost — The most effective FinOps programmes push unit cost visibility directly to the teams that control it. When a platform team can see the per-request cost of their messaging infrastructure, they make fundamentally different architectural choices than when cloud bills are aggregated into a single finance line item.

Tagging and Showback — Without consistent resource tagging, cost attribution is impossible. Establishing mandatory tagging standards (team, product, environment, cost-centre) as a policy-as-code check in your CI pipeline ensures that every resource deployed is immediately attributable to a budget owner.

Commitment and Savings Plans — Reserved Instances and Committed Use Discounts offer 30–70% savings on stable baseline workloads. Most organisations are underusing them not because they lack data, but because engineering and finance teams have no shared process for making commitment decisions.

Rightsizing — Cloud providers consistently provision more compute than applications actually consume. Rightsizing analyses using actual utilisation data (not provisioned capacity) typically find 20–35% immediate savings with no performance impact.

The organisations that execute FinOps most effectively treat cost as an engineering metric alongside latency, error rate, and availability.""",
    ),
    FullArticle(
        id = 3,
        data = ArticleData(
            id = 3,
            title = "API-First Design: A Strategic Blueprint",
            subtitle = "Why product-grade APIs demand more than technical standards and versioning rules",
            imageUrl = "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800",
        ),
        content = """The API-first movement has moved enterprise architecture away from integration as an afterthought toward treating APIs as primary product interfaces — with all the design rigour, version governance, and consumer experience investment that implies.

Most API programmes stall not on technical standards but on organisational alignment:

Design Before Implementation — API contracts should be defined and reviewed before implementation begins, using OpenAPI Specification as the source of truth. Mock servers generated from the contract let consumer teams begin integration work in parallel with producers — compressing delivery timelines by weeks.

Consumer-Driven Contract Testing — Pact and similar frameworks enable consumer teams to publish their expectations of a provider API, and providers to verify they satisfy every consumer's contract in CI. This eliminates the class of production failures caused by undocumented API changes.

API Governance Models — Federated API governance — where a central platform team sets standards and tooling, while individual product teams own their API designs — balances autonomy with consistency. Central review gates slow delivery; no governance produces fragmentation that compounds with every integration.

Developer Experience as a Product Discipline — API documentation, onboarding guides, SDK generation, and changelog management are developer experience investments that directly determine adoption. APIs consumed by external partners require the same product management attention as customer-facing features.

Versioning Strategy — URI versioning (/v1/, /v2/) is operationally simple but creates long-lived URL debt. Header-based versioning is cleaner but less discoverable. The right choice depends on your consumer base; what matters is that the decision is deliberate and consistently enforced.

NexOrion's API strategy practice helps organisations design governance models that enable velocity without sacrificing coherence.""",
    ),
    FullArticle(
        id = 4,
        data = ArticleData(
            id = 4,
            title = "Zero-Trust Architecture in Practice",
            subtitle = "Moving beyond the perimeter model — real-world enterprise network segmentation",
            imageUrl = "https://images.unsplash.com/photo-1614064641938-3bbee52942c7?w=800",
        ),
        content = """Zero-trust has become one of the most overused terms in enterprise security — simultaneously meaning everything and nothing, depending on the vendor making the claim. Beneath the marketing noise, the architectural principle is straightforward and consequential: never trust, always verify, regardless of network location.

The shift from perimeter-based to zero-trust security reflects a reality that most enterprises reached years before the terminology caught up: the perimeter dissolved when organisations embraced cloud, remote work, and SaaS applications that process sensitive data outside any corporate boundary.

Practical implementation requires decisions in four domains:

Identity as the New Perimeter — Every request — from users, services, and devices — must be authenticated and authorised based on verified identity, not assumed trust from network position. Strong MFA and continuous session risk evaluation are prerequisites, not advanced features.

Microsegmentation — Flat internal networks that permit lateral movement are the primary reason ransomware propagates so effectively. Microsegmentation using software-defined networking limits blast radius by ensuring that a compromised host can reach only the resources it legitimately needs.

Device Health Verification — Network access decisions should incorporate device posture: is the operating system patched? Is endpoint detection active? Is disk encryption enabled? Device health attestation integrates these signals into access control policy automatically.

Least-Privilege Service-to-Service Communication — In modern architectures, services communicate with each other as frequently as they communicate with users. Service mesh technologies (Istio, Linkerd) enforce mTLS between services and provide fine-grained authorisation policies at the workload level.

The organisations that succeed with zero-trust treat it as a programme, not a product purchase.""",
    ),
)

@Composable
fun ArticleDetailScreen(
    articleId: Int,
    modifier: Modifier = Modifier,
) {
    val article = fullArticles.firstOrNull { it.id == articleId }

    if (article != null) {
        ArticleDetailContent(
            article = article,
            modifier = modifier,
        )
    }
}

@Composable
private fun ArticleDetailContent(
    article: FullArticle,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 32.dp),
    ) {
        item {
            Box {
                AsyncImage(
                    model = article.data.imageUrl,
                    contentDescription = article.data.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)),
                    contentScale = ContentScale.Crop,
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .background(MaterialTheme.colorScheme.primary)
                        .align(Alignment.BottomStart),
                )
            }
        }

        item {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = article.data.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    lineHeight = 34.sp,
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = article.data.subtitle,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 20.sp,
                )

                Spacer(modifier = Modifier.height(18.dp))

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.primary,
                    thickness = 2.dp,
                    modifier = Modifier.fillMaxWidth(0.2f),
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = article.content,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 15.sp,
                    lineHeight = 25.sp,
                )
            }
        }
    }
}
