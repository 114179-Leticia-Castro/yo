# ObraSmart Frontend - with Vercel Speed Insights

This is the frontend application for the ObraSmart user management system, built with Next.js 15 and integrated with Vercel Speed Insights.

## Vercel Speed Insights Integration

This application has been configured with Vercel Speed Insights to track and monitor real-user performance metrics. The integration is complete and ready to use.

### What's Implemented

1. **Speed Insights Package**: The `@vercel/speed-insights` package (v1.1.0) has been added to the project dependencies.

2. **Integration in Root Layout**: The `<SpeedInsights />` component has been added to the root layout (`app/layout.tsx`), which automatically tracks performance metrics across all pages.

3. **Configuration**: The component is placed at the end of the `<body>` tag as recommended, ensuring it doesn't block page rendering.

### How It Works

- The Speed Insights component automatically tracks Core Web Vitals and other performance metrics
- Data is sent to Vercel's analytics platform when the app is deployed
- No additional configuration is required - it works out of the box

### Enabling Speed Insights on Vercel

To start collecting data:

1. Deploy this application to Vercel
2. Go to your project dashboard on Vercel
3. Navigate to the **Speed Insights** tab
4. Click **Enable** to activate the feature
5. After deployment, the `/_vercel/speed-insights/script.js` route will be available

### Verifying the Integration

After deployment, you can verify Speed Insights is working by:

1. Checking the page source for the `/_vercel/speed-insights/script.js` script
2. Looking for the Speed Insights initialization in the browser's Network tab
3. Viewing metrics in the Vercel dashboard after users visit the site

## Getting Started

First, install the dependencies:

```bash
npm install
```

Then, run the development server:

```bash
npm run dev
```

Open [http://localhost:3000](http://localhost:3000) with your browser to see the application.

## Building for Production

To create a production build:

```bash
npm run build
```

To start the production server:

```bash
npm start
```

## Deployment to Vercel

Deploy this app to Vercel using:

```bash
vercel deploy
```

Or connect your Git repository to Vercel for automatic deployments on push.

## Project Structure

- `/app` - Next.js 15 App Router pages and layouts
  - `layout.tsx` - Root layout with Speed Insights integration
  - `page.tsx` - Home page
  - `globals.css` - Global styles with Tailwind CSS
- `/public` - Static assets

## Tech Stack

- **Next.js 15.1.5** - React framework
- **React 19** - UI library
- **TypeScript** - Type safety
- **Tailwind CSS** - Styling
- **Vercel Speed Insights** - Performance monitoring

## Learn More

- [Next.js Documentation](https://nextjs.org/docs)
- [Vercel Speed Insights Documentation](https://vercel.com/docs/speed-insights)
- [Speed Insights Package](https://vercel.com/docs/speed-insights/package)
