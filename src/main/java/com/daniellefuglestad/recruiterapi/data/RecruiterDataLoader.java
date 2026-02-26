package com.daniellefuglestad.recruiterapi.data;

import com.daniellefuglestad.recruiterapi.model.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RecruiterDataLoader {

    private final Profile profile = new Profile(
        "Danielle Fuglestad",
        "Full Stack Software Engineer",
        "Jacksonville, FL",
        "contactme@daniellefuglestad.dev",
        null,
        "Full Stack Software Engineer with 4+ years of experience building enterprise applications at CSX Transportation. Specializes in Java/Spring Boot microservices and Angular applications serving hundreds of daily users. Started in restaurant management when a new POS system sparked curiosity about backend systems — leading to web development studies and a B.S. in Information Science from UNF (Magna Cum Laude). Currently open to new roles and freelance projects.",
        "https://www.linkedin.com/in/daniellefuglestad",
        "https://github.com/daniellefuglestad",
        "https://daniellefuglestad.dev"
    );

    private final List<Experience> experience = List.of(
        new Experience(
            "csx",
            "CSX Transportation",
            "Software Developer",
            "Dec 2021",
            "Present",
            "Jacksonville, FL",
            List.of(
                "Built Angular web component for safety document management — filtering by date, sorting, search by title, and PDF downloads serving 300+ users",
                "Led MOW Zone-to-Division realignment across multiple repositories (Java/Angular), refactoring backend APIs, frontend components, Excel exports, and PDF templates",
                "Architected change management REST API for MEAD-MEL-GIS asset synchronization using Spring Boot and MongoDB with full CRUD operations, validation, and multi-API integration",
                "Managed and published multiple Angular shared libraries to Artifactory, coordinating version updates across consuming applications",
                "Developed Java/Spring Boot microservices and Angular applications supporting critical business operations",
                "Built and maintained CI/CD pipelines using Jenkins and deployed applications to OpenShift"
            )
        ),
        new Experience(
            "florida-blue",
            "Florida Blue",
            "Product Performance Intern III",
            "May 2021",
            "Dec 2021",
            "Jacksonville, FL",
            List.of(
                "Conducted product rationalization analysis to evaluate product performance and success metrics, supporting data-driven decisions",
                "Built dashboards to visualize rationalization findings and present insights to stakeholders"
            )
        ),
        new Experience(
            "gottlieb",
            "Gottlieb LLC",
            "Business Intelligence Intern",
            "Jan 2021",
            "May 2021",
            "Jacksonville, FL",
            List.of(
                "Built interactive dashboards and reports using Power BI and Tableau for business stakeholders",
                "Troubleshot dashboard issues and communicated directly with end users to resolve bugs and implement requested features",
                "Wrote SQL queries and created stored procedures to power dashboard data sources"
            )
        ),
        new Experience(
            "unf-ta",
            "University of North Florida",
            "Teaching Assistant",
            "Jan 2021",
            "May 2021",
            "Jacksonville, FL",
            List.of(
                "Graded student assignments and provided feedback for a university relational databases course"
            )
        ),
        new Experience(
            "giving-closet",
            "The Giving Closet Project, UNF",
            "Web Application Developer",
            "Aug 2020",
            "Aug 2021",
            "Jacksonville, FL",
            List.of(
                "Built volunteer intake web application using ASP.NET MVC and Azure as senior capstone project",
                "Developed volunteer intake forms and account management system where volunteers could track hours, log volunteering locations, and obtain organizational sign-off"
            )
        ),
        new Experience(
            "regency",
            "Regency Centers",
            "Technology Leadership Associate",
            "Aug 2020",
            "Dec 2020",
            "Jacksonville, FL",
            List.of(
                "Built Power BI dashboards for commercial real estate management company",
                "Referred to Gottlieb LLC for continued business intelligence internship based on performance"
            )
        )
    );

    private final List<Education> education = List.of(
        new Education(
            "unf-is",
            "University of North Florida",
            "B.S.",
            "Information Science",
            "2021",
            "Magna Cum Laude"
        ),
        new Education(
            "unf-psych",
            "University of North Florida",
            "B.A.",
            "Psychology",
            "2021",
            null
        )
    );

    private final List<Skill> skills = List.of(
        // Frontend
        new Skill("Angular", "frontend", 90, 4),
        new Skill("TypeScript", "frontend", 88, 4),
        new Skill("HTML5 / CSS3", "frontend", 90, 5),
        new Skill("JavaScript", "frontend", 85, 5),
        new Skill("Tailwind CSS", "frontend", 80, 2),
        new Skill("React", "frontend", 75, 2),
        new Skill("Next.js", "frontend", 70, 1),
        new Skill("Hugo", "frontend", 80, 2),
        new Skill("Framer Motion", "frontend", 65, 1),

        // Backend
        new Skill("Java", "backend", 92, 4),
        new Skill("REST APIs", "backend", 90, 4),
        new Skill("Spring Boot", "backend", 90, 4),
        new Skill("Microservices", "backend", 85, 4),
        new Skill("JUnit / MockMvc", "backend", 85, 4),
        new Skill("Maven", "backend", 80, 4),
        new Skill("Oracle / SQL", "backend", 80, 4),
        new Skill("MongoDB", "backend", 75, 3),

        // DevOps
        new Skill("Git", "devops", 90, 5),
        new Skill("Agile / Scrum", "devops", 88, 4),
        new Skill("JIRA", "devops", 85, 4),
        new Skill("GitHub Copilot", "devops", 80, 2),
        new Skill("AI Tools", "devops", 80, 2),
        new Skill("Docker", "devops", 78, 3),
        new Skill("Jenkins CI/CD", "devops", 80, 4),
        new Skill("SEO", "devops", 75, 2),
        new Skill("OpenShift / K8s", "devops", 72, 3),
        new Skill("Netlify", "devops", 75, 2),
        new Skill("Google Analytics", "devops", 70, 2),
        new Skill("Datadog", "devops", 70, 3),
        new Skill("Render", "devops", 70, 1),
        new Skill("Tableau", "devops", 75, 3),
        new Skill("Power BI", "devops", 75, 3)
    );

    private final List<Project> projects = List.of(
        new Project(
            "thepointspup",
            "ThePointsPup",
            "A travel blog about scoring free hotel stays using credit card points — with a focus on traveling with large dogs. Covers hotel and airline pet policies, dog-friendly destinations, and trip reports.",
            null,
            "https://thepointspup.com",
            List.of("Hugo", "Travel", "SEO", "Blog")
        ),
        new Project(
            "glp1-after-denial",
            "GLP1 After Denial",
            "A health & wellness affiliate site in the GLP-1 medication niche, built to explore affiliate marketing and SEO optimization. Optimized for AI crawlers (llms.txt). Achieved organic referrals from ChatGPT within 2 months at zero ad spend.",
            null,
            "https://glp1afterdenial.com",
            List.of("Hugo", "Netlify", "SEO", "Google Analytics", "Affiliate Marketing")
        ),
        new Project(
            "pet-policy-api",
            "Pet Policy API",
            "A Spring Boot REST API serving pet policy data for 16 major hotel chains. Full CRUD, smart recommendations, side-by-side comparison, filtering, search, interactive Swagger docs, 69 tests, Docker containerization, and Render deployment.",
            "https://github.com/glp1afterdenial/pet-policy-api",
            "https://pet-policy-api.onrender.com/swagger-ui.html",
            List.of("Java 17", "Spring Boot", "REST API", "OpenAPI/Swagger", "JUnit", "Docker")
        )
    );

    private final List<BlogPost> blog = List.of(
        new BlogPost(
            "chatgpt-traffic",
            "How I Got ChatGPT to Send Me Traffic: Building an AI-Optimized Affiliate Site",
            "2026-02-25",
            "I built a niche affiliate site, optimized it for AI crawlers instead of just Google, and grew organic traffic from ChatGPT in under 2 months with zero ad spend.",
            "https://daniellefuglestad.dev/blog/how-i-got-chatgpt-to-send-me-traffic/",
            List.of("SEO", "AI", "Side Project", "Entrepreneurship")
        ),
        new BlogPost(
            "women-in-tech",
            "Together We Are Stronger: Women Supporting Women in Tech",
            "2026-02-17",
            "How the women I met in school and in my career pushed me past imposter syndrome and changed the trajectory of my life.",
            "https://daniellefuglestad.dev/blog/women-in-tech-together-we-are-stronger/",
            List.of("Women in Tech", "Career", "Personal")
        ),
        new BlogPost(
            "building-thepointspup",
            "Building ThePointsPup: A Travel Blog for Dog Owners",
            "2026-02-03",
            "How I built a niche travel blog to help people travel for free with large dogs — and what I'm learning about SEO along the way.",
            "https://daniellefuglestad.dev/blog/building-thepointspup/",
            List.of("Side Project", "SEO", "Hugo", "Entrepreneurship")
        ),
        new BlogPost(
            "portfolio-site",
            "How I Built This Portfolio Site",
            "2026-01-20",
            "A breakdown of the tech stack, design decisions, and lessons learned building daniellefuglestad.dev from scratch.",
            "https://daniellefuglestad.dev/blog/how-i-built-my-portfolio-site/",
            List.of("Next.js", "React", "Technical", "Web Dev")
        ),
        new BlogPost(
            "career-change",
            "From Restaurant Manager to Software Engineer",
            "2026-01-06",
            "How 10 years in restaurants, a buggy POS system, and a Google search changed my entire career path.",
            "https://daniellefuglestad.dev/blog/from-restaurant-manager-to-software-engineer/",
            List.of("Career", "Personal", "Tech Journey")
        )
    );

    private final ResumeInfo resumeInfo = new ResumeInfo(
        "https://daniellefuglestad.dev/resume.pdf",
        "2026-02-01",
        "PDF"
    );

    public Profile getProfile() { return profile; }
    public List<Experience> getExperience() { return experience; }
    public List<Education> getEducation() { return education; }
    public List<Skill> getSkills() { return skills; }
    public List<Project> getProjects() { return projects; }
    public List<BlogPost> getBlog() { return blog; }
    public ResumeInfo getResumeInfo() { return resumeInfo; }
}
