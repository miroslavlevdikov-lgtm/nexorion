package gbcorp.c133.nexorion.pro.ui.composable.screen.article

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gbcorp.c133.nexorion.pro.R
import gbcorp.c133.nexorion.pro.ui.composable.screen.home.ArticleData
import gbcorp.c133.nexorion.pro.ui.theme.GoldAccent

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
            title = "The Future of Enterprise Cloud Computing in 2026",
            subtitle = "Trends, multi-cloud strategies, and what enterprises need to prepare for",
            imageRes = R.drawable.img_article_cloud,
        ),
        content = """Cloud computing continues to evolve at a rapid pace, reshaping how enterprises build, deploy, and manage their technology infrastructure.

Multi-cloud strategies have become the norm for enterprise organizations seeking to avoid vendor lock-in while maximizing performance and cost efficiency. In 2026, we're seeing a significant shift toward edge computing integration with cloud platforms.

Key trends shaping enterprise cloud computing:

Hybrid Cloud Maturity — Organizations are moving beyond simple hybrid deployments to sophisticated orchestration across on-premises, public, and private cloud environments. The boundaries between these environments are becoming increasingly seamless.

AI-Optimized Infrastructure — Cloud providers are introducing specialized hardware and services designed specifically for AI and machine learning workloads. GPU clusters, TPU access, and pre-trained model hosting are now standard offerings.

Sustainability-Driven Architecture — Green computing initiatives are influencing cloud architecture decisions, with companies prioritizing energy-efficient data centers and carbon-neutral operations. Cloud providers are competing on sustainability metrics.

Enhanced Security Posture — Zero-trust architectures are becoming standard in cloud deployments, with automated compliance monitoring and threat detection integrated at every layer of the stack.

Cost Optimization — FinOps practices have matured, giving organizations better visibility and control over their cloud spending through automated resource management and intelligent scaling.

As enterprises navigate this evolving landscape, partnering with experienced IT consultants becomes essential for developing strategies that align technology investments with business objectives. The complexity of modern cloud environments demands expertise that spans multiple platforms, security frameworks, and compliance requirements.""",
    ),
    FullArticle(
        id = 2,
        data = ArticleData(
            id = 2,
            title = "Zero Trust Security: A Practical Implementation Guide",
            subtitle = "Cybersecurity best practices for modern enterprises",
            imageRes = R.drawable.img_article_security,
        ),
        content = """The traditional castle-and-moat security model is no longer sufficient in today's distributed work environment. Zero Trust represents a fundamental shift in how organizations approach cybersecurity.

Zero Trust is not a single technology but a comprehensive security framework built on the principle of "never trust, always verify." Every access request is fully authenticated, authorized, and encrypted before granting access.

Core principles of Zero Trust implementation:

Identity Verification — Implement strong multi-factor authentication (MFA) for all users, regardless of their location or network. Biometric authentication and hardware tokens provide the strongest protection against credential theft.

Least Privilege Access — Grant users the minimum level of access required to perform their tasks. Regularly review and adjust permissions to prevent privilege creep that accumulates over time.

Micro-Segmentation — Divide your network into small, isolated segments to limit lateral movement in case of a breach. Each segment should have its own access controls and monitoring.

Continuous Monitoring — Deploy real-time monitoring and analytics to detect anomalous behavior. Use AI-powered tools to identify potential threats before they escalate into full-scale incidents.

Device Trust — Ensure all devices accessing corporate resources meet security requirements. Implement endpoint detection and response (EDR) solutions to maintain visibility across all endpoints.

Implementation roadmap for organizations:

1. Assess your current security posture and identify gaps
2. Define your protect surface — critical data, assets, applications, services
3. Map transaction flows to understand how data moves through your organization
4. Build a Zero Trust architecture around your protect surface
5. Create Zero Trust policies and automate enforcement
6. Monitor, maintain, and iterate continuously

Orion Tec Consult provides comprehensive Zero Trust assessments and implementation services tailored to your organization's specific security needs and compliance requirements.""",
    ),
    FullArticle(
        id = 3,
        data = ArticleData(
            id = 3,
            title = "How AI is Reshaping IT Consulting",
            subtitle = "AI-driven automation insights and their impact on business",
            imageRes = R.drawable.img_article_ai,
        ),
        content = """Artificial intelligence is fundamentally transforming the IT consulting industry, creating new paradigms for how consultancies deliver value to their clients.

The integration of AI into consulting practices is creating unprecedented opportunities for efficiency, insight, and value creation. Forward-thinking consultancies are leveraging AI to deliver faster, more accurate, and more comprehensive services.

Key areas where AI is making an impact:

Automated Code Review and Analysis — AI tools can now analyze codebases in minutes, identifying security vulnerabilities, performance bottlenecks, and architectural improvements that would take human consultants days to discover manually.

Predictive Infrastructure Management — Machine learning algorithms can predict system failures, capacity needs, and performance issues before they impact business operations, enabling proactive rather than reactive management strategies.

Intelligent Process Automation — Beyond simple RPA, AI-driven automation can handle complex decision-making processes, reducing manual intervention while maintaining accuracy and regulatory compliance.

Data-Driven Strategy — AI analytics tools provide deeper insights into business data, enabling consultants to offer more precise and actionable strategic recommendations backed by quantitative analysis.

Enhanced Customer Experience — AI-powered chatbots, recommendation engines, and personalization tools are helping businesses deliver superior customer experiences that drive retention and growth.

The future of IT consulting lies in the synergy between human expertise and AI capabilities. While AI excels at data processing, pattern recognition, and repetitive tasks, human consultants bring strategic thinking, creativity, and relationship management that AI cannot replicate.

At Orion Tec Consult, we embrace AI as a powerful tool that amplifies our consultants' capabilities, enabling us to deliver more value to our clients in less time. Our approach combines cutting-edge AI tools with decades of industry expertise to provide solutions that are both innovative and practical.""",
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
        contentPadding = PaddingValues(bottom = 24.dp),
    ) {
        item {
            Image(
                painter = painterResource(id = article.data.imageRes),
                contentDescription = article.data.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop,
            )
        }

        item {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = article.data.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = article.data.subtitle,
                    color = GoldAccent,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                )

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = article.content,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                )
            }
        }
    }
}
