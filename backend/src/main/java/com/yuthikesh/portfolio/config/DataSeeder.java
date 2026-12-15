package com.yuthikesh.portfolio.config;

import com.yuthikesh.portfolio.model.ProjectItem;
import com.yuthikesh.portfolio.repository.ProjectItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProjectItemRepository projectRepo;

    public DataSeeder(ProjectItemRepository projectRepo) {
        this.projectRepo = projectRepo;
    }

    @Override
    public void run(String... args) {
        Set<String> existingCodes = projectRepo.findAll().stream()
                .map(ProjectItem::getIndexCode)
                .collect(Collectors.toSet());

        List<ProjectItem> allProjects = List.of(
            create("01", "SPLITWISE FULL-STACK", "Spring Boot, PostgreSQL, React, Recharts", "FULL-STACK",
                "Full-stack group expense-splitting platform featuring automated debt simplification, PostgreSQL persistence, and interactive Recharts analytics.",
                List.of("Normalized PostgreSQL schema for groups, transactions, and settlements.",
                        "Spring Boot REST APIs with transactional balance recalculation.",
                        "Real-time Recharts visual dashboards for spending breakdown."),
                List.of("Java", "Spring Boot", "PostgreSQL", "React", "Recharts"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("02", "HYPERLOCAL MICRO-TASK MARKETPLACE", "Spring Boot, PostgreSQL, TypeScript, React", "FULL-STACK",
                "Peer-to-peer community service and micro-task platform backed by Java Spring Boot REST APIs and PostgreSQL.",
                List.of("Spring Boot REST architecture with role-based task lifecycle endpoints.",
                        "PostgreSQL relational indexing for hyperlocal task discovery.",
                        "TypeScript + React frontend with real-time status updates."),
                List.of("Java", "Spring Boot", "PostgreSQL", "TypeScript", "React"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("03", "INTERACTIVE REACT QUIZ", "React, Vite, 3D Animations", "FULL-STACK",
                "High-speed React + Vite 8-question timed quiz engine featuring smooth 3D card-flip transitions and live score analytics.",
                List.of("8-question timed quiz engine with instant feedback states.",
                        "Fluid 3D CSS flip animations and keyboard-accessible controls.",
                        "Ultra-fast Vite bundle optimized for mobile and desktop browsers."),
                List.of("React", "Vite", "3D CSS Flip", "JavaScript"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("04", "AR HUMAN ANATOMY SYSTEM", "Augmented Reality, Sathyabama", "AI & SYSTEMS",
                "Interactive Augmented Reality 3D educational platform built at Sathyabama for exploring layered human anatomical structures.",
                List.of("Real-time 3D anatomical overlays for spatial medical learning.",
                        "Interactive layer toggling and rotation designed for lab demos.",
                        "Flagship academic innovation project at Sathyabama Institute."),
                List.of("Augmented Reality", "3D Modeling", "Spatial UI"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("05", "RESILIENT ECO-VILLAGE NETWORK", "Cisco Packet Tracer, IoT", "NETWORKING",
                "Fault-tolerant IoT telemetry and smart agriculture community network topology architected and verified in Cisco Packet Tracer.",
                List.of("Segmented VLANs & subnetting for smart agriculture IoT sensors.",
                        "Redundant routing paths ensuring zero single-point failure.",
                        "End-to-end packet flow validation and router ACL hardening."),
                List.of("Cisco Packet Tracer", "IoT Telemetry", "VLANs", "Routing"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("06", "VISION-CONTROLLED ROBOTIC HAND", "OpenCV, MediaPipe, Arduino", "AI & SYSTEMS",
                "Real-time computer-vision gesture tracking system mirroring live human finger movements onto servo-actuated robotic fingers.",
                List.of("21-point hand landmark tracking via OpenCV & MediaPipe.",
                        "Low-latency serial bridge streaming finger angles to Arduino.",
                        "Synchronized multi-servo actuation replicating live hand gestures."),
                List.of("OpenCV", "MediaPipe", "Python", "Arduino"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("07", "ADAPTIVE NOISE CANCELLATION", "MATLAB, Python, NLMS", "AI & SYSTEMS",
                "Digital Signal Processing pipeline combining NLMS adaptive filtering with Spectral Subtraction in MATLAB and Python.",
                List.of("Hybrid NLMS adaptive filter + Spectral Subtraction architecture.",
                        "Significant SNR improvement on noisy speech audio datasets.",
                        "Cross-validated DSP waveforms across MATLAB and Python."),
                List.of("MATLAB", "Python", "NLMS Filter", "DSP"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("08", "CLOSEST PAIR OF POINTS", "Algorithms Research & DAA", "AI & SYSTEMS",
                "Divide-and-conquer Design & Analysis of Algorithms (DAA) implementation with empirical benchmarks and formal research paper.",
                List.of("O(n log n) divide-and-conquer geometric proximity algorithm.",
                        "Benchmarked runtime scaling against O(n^2) brute-force baselines.",
                        "Documented formal complexity proofs and charts in a research paper."),
                List.of("Divide & Conquer", "DAA", "Python", "Research Paper"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("09", "PROJECT COMPASS UI", "Figma, Android UI/UX, Zidio", "FULL-STACK",
                "End-to-end mobile interface and navigation design system created in Figma during the Zidio Development Internship.",
                List.of("High-fidelity mobile screens and interactive Figma prototypes.",
                        "Consistent typography scale, spacing tokens, and dark-mode contrast.",
                        "Published structured UI documentation and assets on GitHub."),
                List.of("Figma", "Android UI/UX", "Prototyping", "Design System"),
                "https://github.com/yuthikesh2012-bot/Project"),

            create("10", "LISTEDINDIA ANALYTICS", "SQLite, Power BI, Bluestock", "FULL-STACK",
                "Financial market data pipeline and Power BI analytics suite built during the Bluestock Fintech Virtual Data Analyst Internship.",
                List.of("Designed normalized SQLite schema for listed equity datasets.",
                        "Performed exploratory data analysis (EDA) on market fundamentals.",
                        "Built executive Power BI dashboards with interactive KPI filters."),
                List.of("SQLite", "Power BI", "SQL", "EDA"),
                "https://github.com/yuthikesh2012-bot/Project")
        );

        for (ProjectItem p : allProjects) {
            if (!existingCodes.contains(p.getIndexCode())) {
                projectRepo.save(p);
            }
        }
    }

    private ProjectItem create(String index, String title, String subtitle, String category,
                               String summary, List<String> highlights, List<String> tech, String githubUrl) {
        ProjectItem p = new ProjectItem();
        p.setIndexCode(index);
        p.setTitle(title);
        p.setSubtitle(subtitle);
        p.setCategory(category);
        p.setSummary(summary);
        p.setHighlights(highlights);
        p.setTech(tech);
        p.setGithubUrl(githubUrl);
        return p;
    }
}